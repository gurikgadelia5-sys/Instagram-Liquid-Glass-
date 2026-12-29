package com.liquidglass.app.hook;

import io.github.libxposed.api.XposedModule;

public class MainModule extends XposedModule {
    public MainModule() {
        super();
    }

    @Override
    public void onModuleLoaded(
        io.github.libxposed.api.XposedModuleInterface.ModuleLoadedParam param
    ) {
        super.onModuleLoaded(param);
        log(3, "LiquidGlass", "Module loaded: " + param.getProcessName());
    }
}
