def call(String directory, String mavenCommand) {
    dir(directory) {
        sh "${mavenCommand}"
    }
}