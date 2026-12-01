# CHANGELOG

## Unreleased
- Foundation, shared core, entitlement+coupon, Android scanner, docs, CI.
- Fail-closed root optimization apply path (no fake applied state).
- Add OptimizationEngine transaction (apply/verify/keep/rollback) and AdaptiveLoop
  (decide -> optimize -> keep/rollback -> learn with outcome recording).
- Add shared engine tests: safety, thermal, memory, frame-time, network, learning, refresh, visual quality, performance scorer, optimization engine, adaptive loop.
- Add missing PeakRide docs: MAXIMUM_PERFORMANCE, SHIZUKU_ENGINE, OPTIMIZATION_ENGINE, GAME_PROFILES, MONETIZATION, COUPON_SYSTEM, TESTING.
- Add monetization, subscriptions, coupons agent skills.
- Complete AGENTS.md with architecture/shizuku/root/ui/monetization/security rules.
- CI fixes: pass QuickAction primary flag (HomeScreen), guard NotificationManager behind API 24, guard Process.waitFor/destroyForcibly behind API 26.
- Add MacroEngine (recording/playback validation) and tests (macro, BlueStacks-style).

