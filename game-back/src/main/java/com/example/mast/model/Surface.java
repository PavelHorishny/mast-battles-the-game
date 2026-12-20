package com.example.mast.model;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class Surface {
    private SurfaceType surfaceType;

    public Surface(SurfaceType surfaceType){
        this.surfaceType = surfaceType;
    }

    public void setSurfaceType(SurfaceType surfaceType) {
        if(surfaceType == SurfaceType.PORT && this.surfaceType == SurfaceType.LAND) {
            throw new SurfaceException("Land can't be port");
        }
        this.surfaceType = surfaceType;
    }
}
