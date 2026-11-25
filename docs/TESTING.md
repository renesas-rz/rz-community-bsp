# RZ Community BSP Testing

## What's tested?

Whilst this project is provided on an as-is basis, effort is made to verify that
the supported build configurations work using a combination of GitLab CI, LAVA
and local testing.

Things that can be automated in the CI setup are done so for every merge
request.

All builds that are done in the CI setup have OPT\_DEBUG (kas/opt/debug.yml)
enabled in addition to the settings listed in the build/test matrix below.

### Test environment

Tests are run on each supported target using a
[LAVA](https://gitlab.com/lava/lava) environment. The Linux kernel and device
tree binaries are loaded in U-Boot using TFTP. Once booted into the kernel all
testing is done using network mounted filesystems (NFS).

### Bootloaders

The bootloaders (TF-A and U-Boot) built as part of this project are flashed and
used on each platform tested.

The configurations of which bootloader versions are used with which kernel
versions can be seen in the test matrix below.

### Test cases

**uname** \
Definition: [test-uname.yaml](../scripts/lava-templates/test-uname.yaml) \
A simple "boot" test that just checks that we can boot and log in successfully.

**sdk-hello** \
Definition: [test-sdk-hello.yaml](../scripts/lava-templates/test-sdk-hello.yaml) \
Tests that the `hello-test` application that was compiled using the
rz-community-bsp SDK runs successfully on the target.

### Pre-flight checks

In addition to any functional testing various checks are made on the code itself
before anything is merged.

#### yocto-check-layer

This script provides a way to assess how compatible a layer is with the Yocto
Project. More details about the script can be found in the [Yocto dev tasks manual]
(https://docs.yoctoproject.org/dev-manual/layers.html#yocto-check-layer-script).

### pre-commit

We use [pre-commit](https://pre-commit.com/) to check for common mistakes and
to ensure that relevant best practices are followed.

## What's not tested?

Things that cannot be automated in the CI setup are tested manually much less
often. For example:

* Every U-Boot version
* Every TF-A version

Over time we hope to enhance CI support further.

## CI build/test matrix

The table below details every build combination that is currently run in CI.

| Yocto | Image | Kernel | U-Boot | TF-A | Machine | Test Cases | Bootloaders Tested |
| --- | --- | --- | --- | --- | --- | --- | --- |
| Scarthgap<br>Wrynose<br>Blacksail | renesas-image-minimal | Mainline | Mainline v2023.10 | Mainline v2.9.0 | hihope-rzg2h<br>hihope-rzg2m<br>hihope-rzg2n<br>ek874 | uname | Yes |
| Scarthgap<br>Wrynose<br>Blacksail | renesas-image-minimal | LTS v6.6 | Mainline v2023.10 | Mainline v2.9.0 | hihope-rzg2h<br>hihope-rzg2m<br>hihope-rzg2n<br>ek874 | uname | Yes |
| Scarthgap<br>Wrynose<br>Blacksail | renesas-image-minimal | LTS v6.12 | Mainline v2023.10 | Mainline v2.9.0 | hihope-rzg2h<br>hihope-rzg2m<br>hihope-rzg2n<br>ek874 | uname | Yes |
| Scarthgap<br>Wrynose<br>Blacksail | renesas-image-minimal | LTS v6.18 | Mainline v2023.10 | Mainline v2.9.0 | hihope-rzg2h<br>hihope-rzg2m<br>hihope-rzg2n<br>ek874 | uname | Yes |
| Scarthgap<br>Wrynose<br>Blacksail | renesas-image-minimal | CIP SLTS v5.10 | Mainline v2023.10 | Mainline v2.9.0 | hihope-rzg2h<br>hihope-rzg2m<br>hihope-rzg2n<br>ek874 | uname | Yes |
| Scarthgap<br>Wrynose<br>Blacksail | renesas-image-minimal | CIP SLTS v6.1 | Mainline v2023.10 | Mainline v2.9.0 | hihope-rzg2h<br>hihope-rzg2m<br>hihope-rzg2n<br>ek874 | uname | Yes |
| Scarthgap<br>Wrynose<br>Blacksail | renesas-image-minimal (with SDK) | CIP SLTS v6.12 | Mainline v2023.10 | Mainline v2.9.0 | hihope-rzg2h<br>hihope-rzg2m<br>hihope-rzg2n<br>ek874 | uname<br>sdk-hello | Yes |
| Scarthgap<br>Wrynose<br>Blacksail | renesas-image-minimal | Renesas BSP v6.12 | Renesas BSP v2024.07 | Renesas BSP v2.10.5 | hihope-rzg2h<br>hihope-rzg2m<br>hihope-rzg2n<br>ek874<br>smarc-rzg2l<br>smarc-rzg2lc<br>smarc-rzg2ul<br>smarc-rzv2l<br>rzv2h-evk | uname | Yes |
| Scarthgap<br>Wrynose<br>Blacksail | renesas-image-minimal | Mainline | Renesas BSP v2024.07 | Renesas BSP v2.10.5 | smarc-rzg2l<br>smarc-rzg2lc<br>smarc-rzg2ul<br>smarc-rzv2l<br>rzv2h-evk | uname | Yes |
| Scarthgap<br>Wrynose<br>Blacksail | renesas-image-minimal | LTS v6.6 | Renesas BSP v2024.07 | Renesas BSP v2.10.5 | smarc-rzg2l<br>smarc-rzg2lc<br>smarc-rzg2ul<br>smarc-rzv2l | uname | Yes |
| Scarthgap<br>Wrynose<br>Blacksail | renesas-image-minimal | LTS v6.12 | Renesas BSP v2024.07 | Renesas BSP v2.10.5 | smarc-rzg2l<br>smarc-rzg2lc<br>smarc-rzg2ul<br>smarc-rzv2l | uname | Yes |
| Scarthgap<br>Wrynose<br>Blacksail | renesas-image-minimal | LTS v6.18 | Renesas BSP v2024.07 | Renesas BSP v2.10.5 | smarc-rzg2l<br>smarc-rzg2lc<br>smarc-rzg2ul<br>smarc-rzv2l<br>rzv2h-evk | uname | Yes |
| Scarthgap<br>Wrynose<br>Blacksail | renesas-image-minimal | CIP SLTS v5.10 | Renesas BSP v2024.07 | Renesas BSP v2.10.5 | smarc-rzg2l<br>smarc-rzg2lc<br>smarc-rzg2ul<br>smarc-rzv2l | uname | Yes |
| Scarthgap<br>Wrynose<br>Blacksail | renesas-image-minimal | CIP SLTS v6.1 | Renesas BSP v2024.07 | Renesas BSP v2.10.5 | smarc-rzg2l<br>smarc-rzg2lc<br>smarc-rzg2ul<br>smarc-rzv2l<br>rzv2h-evk | uname | Yes |
| Scarthgap<br>Wrynose<br>Blacksail | renesas-image-minimal (with SDK) | CIP SLTS v6.12 | Renesas BSP v2024.07 | Renesas BSP v2.10.5 | smarc-rzg2l<br>smarc-rzg2lc<br>smarc-rzg2ul<br>smarc-rzv2l<br>rzv2h-evk | uname<br>sdk-hello | Yes |
