package com.example.mast.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Surface {
    private SurfaceType surfaceType;
    private Unit unit;

    public Surface(SurfaceType surfaceType){
        this.surfaceType = surfaceType;
    }
}
