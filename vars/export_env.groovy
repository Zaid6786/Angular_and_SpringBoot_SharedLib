def call(String backendDir, String backendScript, String frontendDir, String frontendScript) {

    parallel(
        "Backend env setup": {
            stage("Backend env setup") {
                dir(backendDir) {
                    sh "bash ${backendScript}"
                }
            }
        },

        "Frontend env setup": {
            stage("Frontend env setup") {
                dir(frontendDir) {
                    sh "bash ${frontendScript}"
                }
            }
        }
    )
}