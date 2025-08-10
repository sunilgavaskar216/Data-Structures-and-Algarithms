import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test {

	static void display() {
		String name = "sunil gavaskar sunil ";
		HashMap<Character, Integer> map = new HashMap();
		for (char c : name.toCharArray()) {
			if (c != ' ') {
				map.put(c, map.getOrDefault(c, 0) + 1);
			}
		}
		map.entrySet().stream().forEach(ele -> {
			System.out.println(ele.getKey() + " " + ele.getValue());
		});
		HashMap<String, Integer> map2 = new HashMap<String, Integer>();
		for (String c : name.split(" ")) {
			if (c != " ") {
				map2.put(c, map2.getOrDefault(c, 0) + 1);
			}
		}
		map2.entrySet().stream().forEach(ele -> {
			System.out.println(ele.getKey() + " " + ele.getValue());
		});
	}

	static void print(String name) {
//		sunil gavaskar from adoni sunil adoni

		HashMap<Character, Integer> map = new HashMap();

		Map<Character, Long> collect = name.chars().filter(ele->ele!=' ')
				.mapToObj(ele -> (char) ele)
				.collect(Collectors.groupingBy(Function.identity()
						, Collectors.counting()));

		collect.forEach((key, val) -> System.out.println(key+" "+val));
	}

	public static void main(String[] args) {
//		display();
		print("sunil gavaskar sunil ");
	}
}

/*
 * 
 * @Entity
 * 
 * @Table(name ="course_materail") public class CourseMaterial{
 * 
 * 
 * @Id
 * 
 * @GeneratedValue(strategy = GenerationType.AUTO) private String id;
 * 
 * @Column(name = "NAME") private String name;
 * 
 * @JoinColumn( name = "course_id") referencedColumnName = "courseId")
 * 
 * @OneToOne(cascade = CascadeTYpe.ALL, fetch = FetchType.EAGER, fetch =
 * FetchTYpe.LAZY, optional = false; )
 * 
 * @JsonManagedReference private Course course;
 * 
 * }
 * 
 * 
 * public class Course {
 * 
 * @Id
 * 
 * @GeneratedValue(strategy = GenerationType.IDENTITY) private Long courseId;
 * private String title;
 * 
 * @OneToOne( mappedBy = "course_id")
 * 
 * @JsonBackReference private CourseMaterial courseMaterial;
 */
