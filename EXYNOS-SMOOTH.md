# Smooth alpha (Xclipse 920)

Experimental side-by-side package app.wowforeverytouch.s, derived from the working performance branch. Reuse your existing game folder and do not run two launchers together. Do not clear the game data.

Settings > Graphics > Xclipse frame synchronization:
- Balanced (default): existing wrapper forced-sync setting, FIFO, DXGI maxFrameLatency 2.
- Original: previous performance profile for A/B comparison.
- Strict GPU sync: adds RADV_DEBUG=syncshaders, a diagnostic that may substantially reduce FPS.
- Copy fallback: requests software WSI with DRI3 disabled; may be slower or unsupported. This is a fallback, not a confirmed fence fix.

RADV 1.9.5 remains the automatic driver. After first launch, Graphics driver also offers the bundled upstream 1.9.0 for comparison. Both driver ZIPs are hash checked at build time. BCn emulation is disabled for RADV and kept automatic for System. Restart the game between choices; no system properties, root or changes to game files are required for these choices. Test at the same resolution and frame cap. Do not assume a driver or presentation flag is honored until verified in actual gameplay.

This is not a native Vulkan fence implementation, and no FPS or animation correction has been verified on a device. If a mode freezes or crashes, revert to Original or the previous working app; reboot the phone if the GPU hangs. 
