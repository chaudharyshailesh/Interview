package test.com;

import java.util.Map;

final class ImmutableTest {

	private final String name;
	private final String job;
	
	ImmutableTest(String name, String job){
		this.name=name;
		this.job=job;
	}

	public  String getName() {
		return name;
	}

	public  String getJob() {
		return job;
	}

}


