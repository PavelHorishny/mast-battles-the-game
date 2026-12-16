package com.example.mast.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Surface {
    private SurfaceType surfaceType;
    private Unit unit;

    public Surface(SurfaceType surfaceType){
        this.surfaceType = surfaceType;
    }
}
