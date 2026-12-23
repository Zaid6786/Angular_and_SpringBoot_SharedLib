def call(String credentialsId, String repoUrl, String branch, String commitMessage) {
    withEnv([
        "GIT_REPO_URL=${repoUrl}",
        "GIT_TARGET_BRANCH=${branch}",
        "GIT_COMMIT_MESSAGE=${commitMessage}"
    ]) {
        withCredentials([
            gitUsernamePassword(
                credentialsId: credentialsId,
                gitToolName: 'Default'
            )
        ]) {
            sh '''
                echo "Checking repository status:"
                git status

                git config user.name >/dev/null 2>&1 || git config user.name "Jenkins CI"
                git config user.email >/dev/null 2>&1 || git config user.email "jenkins@taughtshare.local"

                echo "Adding changes to Git:"
                git add .

                echo "Committing changes:"
                if git diff --cached --quiet; then
                    echo "No changes to commit."
                else
                    git commit -m "$GIT_COMMIT_MESSAGE"

                    echo "Pushing changes to GitHub:"
                    git push "$GIT_REPO_URL" "HEAD:refs/heads/$GIT_TARGET_BRANCH"
                fi
            '''
        }
    }
}