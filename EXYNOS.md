# ForeverGo Exynos alpha

Experimental fork for Samsung Galaxy S22 Ultra SM-S908B (Exynos 2200, Xclipse 920). No root. Android 14+ is required for RADV. This is not device-tested. The original ForeverGo APK is unaffected.

The APK bundles JimVulkan RADV Xclipse v1.9.5, verifies its published ZIP digest and retains the driver binary and NOTICE. The existing Wine/DXVK Vulkan wrapper is used; successful native loading and D3D11 gameplay are unverified. Automatic selects RADV. The unsupported GPU warning intentionally remains, so the app does not automatically relaunch on an unsupported device. Select 540p in Graphics (or Automatic), leave frame generation off, and try System if RADV fails. Do not share account tokens or unredacted logs.

Build: Actions > Build ForeverGo Exynos APK > Run workflow (main). Download the APK from Releases after successful completion. The alpha is debug signed with an independent app ID; future CI keys may differ. The app downloads game data normally; no Blizzard binaries are redistributed beyond upstream runtime assets.
