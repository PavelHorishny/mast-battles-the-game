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
        if(this.surfaceType!=null){
            if(surfaceType.equals(SurfaceType.PORT)){
                switch (this.surfaceType){
                    case LAND -> throw new SurfaceException("Land cant be port");
                    case WATER -> this.surfaceType = surfaceType;
                }
            }else {
                this.surfaceType = surfaceType;
            }
        }else{
            this.surfaceType = surfaceType;
        }
    }
}
