class Repository{
	
	int repoId;
	String repoName;
	
	Repository(){
		
	}
	
	Repository(int repoId, String repoName){
		this.repoId = repoId;
		this.repoName = repoName;
	}
	
	public void getRepositoryDetails(){
		System.out.println("Repository ID:"+ repoId);
		System.out.println("Repository Name:"+ repoName);
	}
}