package com.example.mast.ws;

import com.example.mast.model.Action;
import tools.jackson.databind.JsonNode;

public record Message (Action action, JsonNode payload) {
}
