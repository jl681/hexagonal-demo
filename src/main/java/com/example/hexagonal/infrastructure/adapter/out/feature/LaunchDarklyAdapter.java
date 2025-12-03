package com.example.hexagonal.infrastructure.adapter.out.feature;

import com.example.hexagonal.application.port.out.FeatureFlagPort;
import com.launchdarkly.sdk.LDUser;
import com.launchdarkly.sdk.server.LDClient;
import org.springframework.stereotype.Component;

@Component
public class LaunchDarklyAdapter implements FeatureFlagPort {

    private final LDClient ldClient;

    public LaunchDarklyAdapter(LDClient ldClient) {
        this.ldClient = ldClient;
    }

    @Override
    public boolean isDiscountEnabled(String userId) {
        LDUser user = new LDUser.Builder(userId).build();
        return ldClient.boolVariation("premium-discount", user, false);
    }
}
