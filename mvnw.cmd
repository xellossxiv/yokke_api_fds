@REM ----------------------------------------------------------------------------
@REM Maven Wrapper startup batch script
@REM ----------------------------------------------------------------------------
@IF "%__MVNW_ARG0_NAME__%"=="" (SET "MVN_CMD=mvn.cmd") ELSE (SET "MVN_CMD=%__MVNW_ARG0_NAME__%")
@SET MAVEN_PROJECTBASEDIR=%~dp0
@SET MAVEN_WRAPPER_JAR=%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.jar

@IF NOT EXIST %MAVEN_WRAPPER_JAR% (
  @ECHO Downloading Maven Wrapper...
  @CALL powershell -Command "$wrapperUrl = 'https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar'; $dest = '%MAVEN_WRAPPER_JAR%'; [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; (New-Object System.Net.WebClient).DownloadFile($wrapperUrl, $dest)"
)

@REM Detect JAVA_HOME
@IF NOT "%JAVA_HOME%"=="" (
  @SET "_JAVA_EXE=%JAVA_HOME%\bin\java.exe"
  GOTO run
)
@FOR /F "tokens=*" %%i IN ('where java 2^>nul') DO (
  @SET "_JAVA_EXE=%%i"
  GOTO run
)
@ECHO Error: JAVA_HOME is not set and no 'java' command found on PATH.
@EXIT /B 1

:run
@"%_JAVA_EXE%" -jar %MAVEN_WRAPPER_JAR% %*
