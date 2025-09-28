package tn.esprit.tpfoyer.services;

import tn.esprit.tpfoyer.DTO.BlocDto;
import tn.esprit.tpfoyer.entities.Bloc;
import tn.esprit.tpfoyer.entities.Chambre;

import java.util.List;

public interface IBlocService {
    public List<Bloc> retrieveAllBloc();
    public Bloc retrieveBloc(Long idBloc);
    public Bloc addBloc(Bloc b);
    public void removeBloc(Long idBloc);
    public Bloc modifyBloc(Bloc bloc);
    BlocDto getBloc(Long idBloc);
    Bloc addBlocEtFoyer(Bloc b);
    public void affecterBlocEtFoyer(Long idBloc,Long idFoyer);
    public void desaffecterBlocFromFoyer(Long idBloc);


}
