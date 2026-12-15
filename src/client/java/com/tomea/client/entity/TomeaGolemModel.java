package com.tomea.client.entity;

import com.geckolib.model.DefaultedEntityGeoModel;
import com.tomea.TomeaBlox;
import com.tomea.entity.TomeaGolemEntity;

// DefaultedEntityGeoModel automatically maps "tomea_golem" to 3 default asset paths:
// 1. Model:     assets/tomeablox/geckolib/models/entity/tomea_golem.geo.json
// 2. Texture:   assets/tomeablox/textures/entity/tomea_golem.png
// 3. Animation: assets/tomeablox/geckolib/animations/entity/tomea_golem.animation.json

public class TomeaGolemModel extends DefaultedEntityGeoModel<TomeaGolemEntity> {

    public TomeaGolemModel() {

        super(TomeaBlox.id("tomea_golem"));
    }
}
