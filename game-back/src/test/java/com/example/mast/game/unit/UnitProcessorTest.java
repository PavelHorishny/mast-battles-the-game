package com.example.mast.game.unit;

import com.example.mast.game.name.NameService;
import com.example.mast.model.FleetSettings;
import com.example.mast.model.GameState;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest

class UnitProcessorTest {


    private final UnitService unitService;
    private final NameService nameService;
    private GameState state = new GameState();

    @Autowired
    UnitProcessorTest(UnitService unitService, NameService nameService) {
        this.unitService = unitService;
        this.nameService = nameService;
    }

    @Test
    void checkFleetGeneration(){
        state.getFleet().keySet().forEach(System.out::println);
        unitService.createFleets(FleetSettings.STANDARD_FLEET,state);
        System.out.println(state.getFleet().size());
        state.getFleet().forEach((player, units) -> {
            units.forEach(System.out::println);
        });
    }

}