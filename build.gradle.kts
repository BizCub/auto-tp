multiloader {
    setMREnvironment(mrEnvs.serverOnly)
    setCFEnvironment(cfEnvs.server)

    configureLoaders {
        if (isFabric) {
            addDependency(
                dependency = getFabricApiDep(),
                isPublishDepEnabled = true
            )
        }
    }
}
