package com.example.mast.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Surface {
    private SurfaceType surfaceType;

    public Surface(SurfaceType surfaceType){
        this.surfaceType = surfaceType;
    }
}
