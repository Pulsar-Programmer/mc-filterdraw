package net.nosam08.filterdraw.config;

import main.walksy.lib.api.WalksyLibApi;
import main.walksy.lib.api.config.Config;


public class FilterDrawWalksyApi implements WalksyLibApi {


    @Override
    public Config define() {
        return new FilterDrawConfigDefinition().define();
    }

}
