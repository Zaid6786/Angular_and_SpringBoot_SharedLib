def call(String backendDir, String backendCommand, String frontendDir, String frontendCommand) {

    parallel(
        "Backend Unit Tests": {
            stage("Backend Unit Tests") {
                dir(backendDir) {
                    sh "${backendCommand}"
                }
            }
        },

        "Frontend Build & Tests": {
            stage("Frontend Build & Tests") {
                dir(frontendDir) {
                    sh "${frontendCommand}"
                }
            }
        }
    )
}