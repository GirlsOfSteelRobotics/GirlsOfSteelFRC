import os
import re
import json
from libraries.scripts.updater.update_vendor_deps import download_latest_vendordeps
from libraries.scripts.updater.replace_gradlerio_files import get_gradlerio_version
from libraries.scripts.git.git_python_wrappers import commit_all_changes

# Maps the vendordep "name" field to the bzlmodRio module that provides it
VENDORDEP_TO_MODULE = {
    "ChoreoLib": "bzlmodrio-choreolib",
    "CTRE-Phoenix (v5)": "bzlmodrio-phoenix",
    "CTRE-Phoenix (v6)": "bzlmodrio-phoenix6",
    "PathplannerLib": "bzlmodrio-pathplannerlib",
    "photonlib": "bzlmodrio-photonlib",
    "REVLib": "bzlmodrio-revlib",
    "Studica": "bzlmodrio-studica",
}

MODULE_FILE = "MODULE.bazel"


def _replace_bazel_dep_version(contents, module_name, version):
    return re.sub(
        r'(bazel_dep\(name = "' + re.escape(module_name) + r'", version = )"[^"]*"',
        r'\g<1>"' + version + '"',
        contents,
    )


def update_bazelrio(auto_commit=True, ignore_cache=False):
    vendor_deps_files = download_latest_vendordeps(ignore_cache)

    with open(MODULE_FILE, "r") as f:
        contents = f.read()

    contents = _replace_bazel_dep_version(contents, "bzlmodrio-allwpilib", get_gradlerio_version())

    for vendor_file in vendor_deps_files:
        with open(vendor_file, "r") as f:
            vendor_dep = json.load(f)

        # Nightly builds are versioned "dev-v...", but bzlmodRio drops that prefix from the module version
        version = vendor_dep["version"].removeprefix("dev-")
        if vendor_dep["name"] == "SnobotSim":
            contents = re.sub(
                'SNOBOTSIM_VERSION = ".*"', f'SNOBOTSIM_VERSION = "{version}"', contents
            )
        elif vendor_dep["name"] in VENDORDEP_TO_MODULE:
            contents = _replace_bazel_dep_version(
                contents, VENDORDEP_TO_MODULE[vendor_dep["name"]], version
            )

    with open(MODULE_FILE, "w") as f:
        f.write(contents)

    if auto_commit:
        commit_all_changes("Auto-Update: Updating bazelrio")


def main():
    if "BUILD_WORKSPACE_DIRECTORY" in os.environ:
        os.chdir(os.environ["BUILD_WORKSPACE_DIRECTORY"])

    update_bazelrio(auto_commit=False, ignore_cache=True)


if __name__ == "__main__":
    # py -m libraries.scripts.updater.update_bazelrio
    main()
