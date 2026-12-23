package exercise_8.Q_1_Demo;

interface IversionControl{
    void commit(String message);
    void push();
    void pull();
}

class GitVersionControl implements IversionControl{
    @Override
    public void commit(String message){
        System.out.println("Commiting change to git with message"+ message);
    }
    @Override
    public void push(){
        System.out.println("Pushing changes to remote git repository");
    }
    @Override
    public void pull(){
        System.out.println("Pulling changes from remote Git repository");
    }
}
class DevelopmentTeam{
    private IversionControl versionControl;
    public DevelopmentTeam(IversionControl vc){
        this.versionControl = vc;
    }
    public void makeCommit(String message){
        versionControl.commit(message);
    }
    public void performPush(){
        versionControl.push();
    }
    public void performPull(){
        versionControl.push();
    }

}
public class DepedndancyInversion {
    public static void  main(String[] args){
        GitVersionControl gitvc = new GitVersionControl();
        DevelopmentTeam team = new DevelopmentTeam(gitvc);
        team.makeCommit("initial commit");
        team.performPull();
        team.performPush();
    }
}
