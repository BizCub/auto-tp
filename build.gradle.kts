plugins {
    id("io.github.bizcub.multiloader")
}

multiloader {
    setMREnvironment(mrEnvs.serverOnly)
    setCFEnvironment(cfEnvs.server)

    versionRange("26.1.2", to = "latest")
    versionRange("1.21.11", from = "1.21.5")
    versionRange("1.21.5", to = "1.21.11")
    versionRange("1.21.1", to = "1.21.4")
    versionRange("1.21.1", from = "1.20.6", loader = "forge")
    versionRange("1.20.1", to = "1.21.4")
    versionRange("1.20.1", to = "1.20.4", loader = "forge")

    if (isFabric) {
        addDependency(
            dependency = "net.fabricmc:fabric-loader:${getDep("fabric")}"
        )
        addDependency(
            dependency = "net.fabricmc.fabric-api:fabric-api:${getDep("fabric-api")}",
            isPublishDepEnabled = true
        )
    }
}
