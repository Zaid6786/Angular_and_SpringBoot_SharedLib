def call(String SonarQubeAPI, String projectName, String projectKey, String binariesPath) {
    withSonarQubeEnv("${SonarQubeAPI}") {
        sh """
            \${SONAR_HOME}/bin/sonar-scanner \
            -Dsonar.projectName=${projectName} \
            -Dsonar.projectKey=${projectKey} \
            -Dsonar.java.binaries=${binariesPath}
        """
    }
}