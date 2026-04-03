@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    https://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.
@REM ----------------------------------------------------------------------------

@REM ----------------------------------------------------------------------------
@REM Apache Maven Wrapper startup batch script
@REM ----------------------------------------------------------------------------

@IF "%__MVNW_ARG0_NAME__%"=="" (SET __MVNW_ARG0_NAME__=%~nx0)
@SET __MVNW_CMD__=
@SET __MVNW_ERROR__=
@SET __MVNW_PWSH_SESSION_FILE__=%TEMP%\%__MVNW_ARG0_NAME__%-%RANDOM%-pwsh.session
@IF NOT "%MVNW_REPOURL%" == "" (SET __MVNW_REPO_URL__=%MVNW_REPOURL%)
@IF "%__MVNW_REPO_URL__%"=="" (SET __MVNW_REPO_URL__=https://repo.maven.apache.org/maven2)

@SET __MVNW_WRAPPER_JAR__=%~dp0.mvn\wrapper\maven-wrapper.jar
@IF NOT EXIST "%__MVNW_WRAPPER_JAR__%" (
  @CALL :downloadMavenWrapper
  @IF ERRORLEVEL 1 GOTO error
)

@FOR /F "usebackq tokens=1,2 delims==" %%A IN ("%~dp0.mvn\wrapper\maven-wrapper.properties") DO (
  @IF "%%A"=="distributionUrl" SET __MVNW_DISTRIBUTION_URL__=%%B
)

@SET __MVNW_DISTRIBUTION_URL__=%__MVNW_DISTRIBUTION_URL__: =%

@SET __MAVEN_CMD__=
@SET __MVNW_MAVEN_HOME__=%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.6-bin\apache-maven-3.9.6
@IF EXIST "%__MVNW_MAVEN_HOME__%\bin\mvn.cmd" (
  SET __MAVEN_CMD__="%__MVNW_MAVEN_HOME__%\bin\mvn.cmd"
) ELSE (
  @CALL :downloadMaven
  @IF ERRORLEVEL 1 GOTO error
  SET __MAVEN_CMD__="%__MVNW_MAVEN_HOME__%\bin\mvn.cmd"
)

@%__MAVEN_CMD__% %*
@GOTO end

:downloadMaven
@ECHO Downloading Maven 3.9.6...
@MKDIR "%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.6-bin" 2>NUL
@powershell -Command "& { $url = 'https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.zip'; $dest = '%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.6-bin\apache-maven-3.9.6-bin.zip'; Invoke-WebRequest -Uri $url -OutFile $dest; Expand-Archive -Path $dest -DestinationPath '%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.6-bin' -Force; Remove-Item $dest }"
@IF ERRORLEVEL 1 (
  ECHO Failed to download Maven. Please install Maven manually from https://maven.apache.org/download.cgi
  EXIT /B 1
)
@EXIT /B 0

:downloadMavenWrapper
@ECHO Downloading Maven Wrapper JAR...
@powershell -Command "& { Invoke-WebRequest -Uri 'https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar' -OutFile '%~dp0.mvn\wrapper\maven-wrapper.jar' }"
@EXIT /B %ERRORLEVEL%

:error
@ECHO An error occurred. Exiting.
@EXIT /B 1

:end
@SET __MVNW_CMD__=
@SET __MVNW_ERROR__=
@SET __MVNW_REPO_URL__=
@SET __MVNW_WRAPPER_JAR__=
@SET __MVNW_DISTRIBUTION_URL__=
@SET __MAVEN_CMD__=
@SET __MVNW_MAVEN_HOME__=
