# Xclipse 920 performance alpha

This branch is separate from main and uses app.wowforeverytouch.p so the working Exynos .x installation is not overwritten. The driver and Vulkan wrapper selection are unchanged. Reuse your existing WoW folder using Game files; do not run both launchers at the same time. Android private runtime files and shader caches are separate, so the first start may stutter. Do not clear the game data.

Changes:
- 450p (800x450) and 600p (1066x600) pixel budgets. 450p renders roughly 31% fewer pixels than 540p at the same aspect ratio.
- Fresh performance installations default to 540p.
- Xclipse frame pacer starts at 30 FPS until the player changes or disables it in the quick menu. No new DXVK limiter is stacked on top.
- 1 GB Mesa shader-cache allowance (previously 512 MB), where the driver honors the setting.
- Verbose DXVK and Wine output only when debug logging is explicitly enabled; launch and periodic diagnostic stats remain.
- Frame generation remains disabled on Xclipse.
- No changes to the RADV binary, login or game data downloader.

Compare in the same area with the same graphics settings after caches warm up. Use the HUD FPS and battery temperature if available; report FPS while stationary, while turning, and after 10 minutes of gameplay. Try 540p then 450p; test with the limiter disabled to measure raw FPS. Device performance is not yet verified.
