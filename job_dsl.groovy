folder('Tools') {
    displayName('Tools')
    description('Folder for miscellaneous tools.')
}


freeStyleJob('Tools/clone-repository') {
    description('Clone a Git repository')
    
    parameters {
        stringParam('GIT_REPOSITORY_URL', '', 'Git URL of the repository to clone')
    }
    
    wrappers {
        preBuildCleanup()
    }
    
    steps {
        shell('git clone "$GIT_REPOSITORY_URL"')
    }
}


freeStyleJob('Tools/SEED') {
    description('Creates jobs dynamically from GitHub repositories')
    
    parameters {
        stringParam('GITHUB_NAME', '', 'GitHub repository owner/repo_name (e.g.: "EpitechIT31000/chocolatine")')
        stringParam('DISPLAY_NAME', '', 'Display name for the job')
    }
    
    steps {
        dsl {
            text('''
freeStyleJob("${DISPLAY_NAME}") {
    description("Automatically generated job for ${GITHUB_NAME}")
    
    properties {
        githubProjectProperty {
            projectUrlStr("https://github.com/${GITHUB_NAME}")
        }
    }
    
    triggers {
        scm('* * * * *')
    }
    
    scm {
        git {
            remote {
                url("https://github.com/${GITHUB_NAME}.git")
            }
            branch('*/main')
        }
    }
    
    wrappers {
        preBuildCleanup()
    }
    
    steps {
        shell('make fclean')
        shell('make')
        shell('make tests_run')
        shell('make clean')
    }
}
            ''')
            removeAction('DISABLE')
            removeViewAction('IGNORE')
        }
    }
}
