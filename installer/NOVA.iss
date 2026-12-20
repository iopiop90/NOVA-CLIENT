\
#define MyAppName "NOVA CLIENT"
#define MyAppVersion "0.1.0"
#define MyAppPublisher "NOVA"
#define MyAppExeName "NOVA.exe"

[Setup]
AppId={{B1A0D7D3-7F64-4E88-A9D5-5A7B8C0D1121}
AppName={#MyAppName}
AppVersion={#MyAppVersion}
AppPublisher={#MyAppPublisher}
DefaultDirName={autopf}\NOVA CLIENT
DefaultGroupName=NOVA CLIENT
OutputDir=..\dist
OutputBaseFilename=NOVA-CLIENT-Setup-0.1.0
ArchitecturesInstallIn64BitMode=x64
ArchitecturesAllowed=x64
PrivilegesRequired=admin
WizardStyle=modern
UninstallDisplayIcon={app}\{#MyAppExeName}
Compression=lzma2
SolidCompression=yes

[Files]
Source: "..\build\package\NOVA\*"; DestDir: "{app}"; Flags: ignoreversion recursesubdirs createallsubdirs

[Icons]
Name: "{group}\NOVA CLIENT"; Filename: "{app}\{#MyAppExeName}"
Name: "{autodesktop}\NOVA CLIENT"; Filename: "{app}\{#MyAppExeName}"; Tasks: desktopicon

[Tasks]
Name: "desktopicon"; Description: "Создать ярлык на рабочем столе"; GroupDescription: "Дополнительные значки:"

[Run]
Filename: "{app}\{#MyAppExeName}"; Description: "Запустить NOVA CLIENT"; Flags: postinstall nowait skipifsilent
