# ClownClient — Windows port

This branch starts the Windows desktop migration of ClownClient.

- Windows desktop UI module: `desktop/`
- Shared launcher core: `core/`
- Host Java agent: `hostagent/`
- Windows installer workflow: `.github/workflows/windows.yml`

Build locally on Windows with JDK 17:

```powershell
.\gradlew.bat :desktop:packageExe :desktop:packageMsi
```

The current desktop UI is a migration scaffold, not feature parity with the Android app yet. Game installation/launch, Microsoft authentication, mod management, Java runtime management, settings persistence, and the remaining Android screens still need their Windows implementations before this can be called a complete launcher.
