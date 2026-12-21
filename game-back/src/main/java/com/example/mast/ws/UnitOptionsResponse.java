package com.example.mast.ws;

import com.example.mast.model.Coordinates;
import com.example.mast.model.ResponseType;

import java.util.List;

public record UnitOptionsResponse(ResponseType type, String unitId, List<Coordinates> reachable) {
}
