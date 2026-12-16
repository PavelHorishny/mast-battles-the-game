package com.example.mast.game.unit;

import com.example.mast.game.name.NameService;
import com.example.mast.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UnitProcessor implements UnitService {

    private final NameService nameService;

    @Override
    public void setUpAllUnits(FleetSettings settings, GameState state) {
/*        ArrayList<Unit> firstFleet = new ArrayList<>();
        firstFleet.addAll(createFleet(settings, true));
        firstFleet.addAll(createFleet(settings, false));

        firstFleet.forEach(unit -> NameProcessor.getInstance().getName(unit));
        firstFleet.forEach(unit -> System.out.println(unit.toString()));
        System.out.println(firstFleet.size());
        System.out.println("Setting up all units with the provided settings.");*/
    }

    @Override
    public void createFleets(FleetSettings settings, GameState state) {
        Arrays.stream(Player.values()).forEach(player -> state.getFleet().put(player,create(player,settings)));
    }

    private List<Unit> create(Player player, FleetSettings settings){
        List <Unit> units = new ArrayList<>();
        if(player != Player.NEUTRAL){
            Arrays.stream(settings.getFortifications()).forEach(fortificationType -> units.add(nameService.getName(UnitFactory.create(player,fortificationType))));
            Arrays.stream(settings.getVessels()).forEach(vesselType -> units.add(nameService.getName(UnitFactory.create(player,vesselType))));
        }
        return units;
    }
}
