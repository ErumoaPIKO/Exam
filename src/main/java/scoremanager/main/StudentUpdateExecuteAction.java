package scoremanager.main;

import bean.School;
import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentUpdateExecuteAction extends Action {
	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
		HttpSession session = req.getSession(); // セッション
		Teacher teacher = (Teacher)session.getAttribute("user");
		School school = teacher.getSchool();
		
		String no = req.getParameter("no");
		String name = req.getParameter("name");
		String class_num = req.getParameter("class_num");
		String ent_year = req.getParameter("ent_year");
		String isAttend = req.getParameter("is_attend");
		
		Student student = new Student();
		StudentDao studentDao = new StudentDao();
		
		student.setStudentNo(no);
		student.setStudentName(name);
		student.setClassNum(class_num);
		student.setEntYear(Integer.parseInt(ent_year));
		student.setAttend(isAttend != null);
        student.setSchool(school);
        
      
        studentDao.save(student);
        
        req.getRequestDispatcher("student_update_done.jsp").forward(req, res);
		}
	}