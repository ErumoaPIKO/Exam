package scoremanager.main;
import java.util.List;

import bean.School;
import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentUpdateAction extends Action {
	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
		HttpSession session = req.getSession(); // セッション
		Teacher teacher = (Teacher)session.getAttribute("user");
		School school = teacher.getSchool();
		
		String no = req.getParameter("no");
		StudentDao dao = new StudentDao();
	        Student student = dao.get(no);
	        
	        ClassNumDao classNumDao = new ClassNumDao();
	        List<String> classNumSet = classNumDao.filter(school);
	        req.setAttribute("class_num_set", classNumSet);
	        req.setAttribute("no", student.getStudentNo());
	        req.setAttribute("name", student.getStudentName());
	        req.setAttribute("ent_year", student.getEntYear());
	        req.getRequestDispatcher("student_update.jsp").forward(req, res);
	}
}