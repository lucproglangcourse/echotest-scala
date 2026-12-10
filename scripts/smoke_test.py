#!/usr/bin/env -S uv run
# /// script
# requires-python = ">=3.12"
# ///
"""Build the application and smoke-test both CLI entry points in separate JVMs."""

from pathlib import Path
import subprocess
import sys

ROOT = Path(__file__).resolve().parent.parent
TIMEOUT_SECONDS = 180


def run_command(command: list[str], stdin: str = "") -> subprocess.CompletedProcess[str]:
    """Run a command from the project root, failing on errors or a timeout."""
    return subprocess.run(
        command,
        cwd=ROOT,
        input=stdin,
        capture_output=True,
        text=True,
        encoding="utf-8",
        timeout=TIMEOUT_SECONDS,
        check=True,
    )


def check_output(name: str, actual: str, expected: str) -> None:
    """Reject any difference in application output, including final newlines."""
    if actual != expected:
        raise AssertionError(f"{name}: expected {expected!r}, got {actual!r}")
    print(f"PASS: {name}")


def main() -> int:
    """Build a distribution and check the noninteractive and interactive CLIs."""
    try:
        run_command([
            "sbt",
            'set Compile / mainClass := Some("edu.luc.cs.cs371.echo.main.Main"); Universal / stage',
        ])
        stages = list((ROOT / "target").glob("out/jvm/scala-*/echotest-scala/universal/stage/lib"))
        if len(stages) != 1:
            raise RuntimeError(f"Expected one staged library directory, found: {stages}")

        java = ["java", "-cp", str(stages[0] / "*")]
        result = run_command([*java, "edu.luc.cs.cs371.echo.main.Main"])
        check_output("main", result.stdout, "hello\nhello  hello\n")

        result = run_command(
            [*java, "edu.luc.cs.cs371.echo.main.Interactive", "--prompt"],
            "hello\nworld\n",
        )
        prompt = "Enter a message to echo (EOF to exit) >"
        check_output("interactive", result.stdout, f"{prompt}hello\n{prompt}world\n{prompt}")
    except subprocess.CalledProcessError as error:
        print(f"Command failed ({error.returncode}): {error.cmd}\n{error.stdout}\n{error.stderr}", file=sys.stderr)
        return 1
    except (OSError, subprocess.TimeoutExpired, RuntimeError, AssertionError) as error:
        print(f"Smoke test failed: {error}", file=sys.stderr)
        return 1
    return 0


if __name__ == "__main__":
    sys.exit(main())