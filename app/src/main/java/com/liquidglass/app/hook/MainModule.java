
package com.liquidglass.app.hook;

import io.github.libxposed.api.XposedModule;
import io.github.libxposed.api.XposedModuleInterface.PackageLoadedParam;

public class MainModule extends XposedModule {

    public MainModule() {
        super();
    }

    @Override
    public void onModuleLoaded(
        io.github.libxposed.api.XposedModuleInterface.ModuleLoadedParam param
    ) {
        super.onModuleLoaded(param);

        log(3, "LiquidGlass",
            "Module loaded: " + param.getProcessName());
    }

    @Override
    public void onPackageLoaded(PackageLoadedParam param) {
        super.onPackageLoaded(param);

        if (!"com.instagram.android".equals(param.getPackageName())) {
            return;
        }

        log(3, "LiquidGlass",
            "Instagram detected!");

        log(3, "LiquidGlass",
            "ClassLoader: " + param.getDefaultClassLoader());

        log(3, "LiquidGlass",
            "Liquid Glass integration initialized.");
    }
}
