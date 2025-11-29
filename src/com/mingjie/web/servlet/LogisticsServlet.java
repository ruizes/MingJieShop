package com.mingjie.web.servlet;

import com.mingjie.domain.Logistics;
import com.mingjie.service.LogisticsService;
import com.mingjie.service.impl.LogisticsServiceImpl;
import com.mingjie.utils.CommonsUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;

@WebServlet("/logistics")
public class LogisticsServlet extends BaseServlet {

    private LogisticsService logisticsService = new LogisticsServiceImpl();

    public void addLogistics(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String oid = request.getParameter("oid");
        String logisticsCompany = request.getParameter("logisticsCompany");
        String logisticsNo = request.getParameter("logisticsNo");
        String logisticsStatus = request.getParameter("logisticsStatus");
        String logisticsInfo = request.getParameter("logisticsInfo");

        if (logisticsCompany == null) {
            // 跳转到添加页面
            request.setAttribute("oid", oid);
            request.getRequestDispatcher("/logistics_add.jsp").forward(request, response);
        } else {
            // 添加物流信息
            Logistics logistics = new Logistics();
            logistics.setLid(CommonsUtils.getUUID());
            logistics.setOid(oid);
            logistics.setLogisticsCompany(logisticsCompany);
            logistics.setLogisticsNo(logisticsNo);
            logistics.setLogisticsStatus(logisticsStatus);
            logistics.setLogisticsInfo(logisticsInfo);
            logistics.setCreateTime(new Date());
            logistics.setUpdateTime(new Date());

            logisticsService.addLogistics(logistics);

            response.sendRedirect(request.getContextPath() + "/admin/order/list.jsp");
        }
    }

    public void updateLogistics(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String lid = request.getParameter("lid");
        String logisticsCompany = request.getParameter("logisticsCompany");
        String logisticsNo = request.getParameter("logisticsNo");
        String logisticsStatus = request.getParameter("logisticsStatus");
        String logisticsInfo = request.getParameter("logisticsInfo");

        if (logisticsCompany == null) {
            // 跳转到更新页面
            Logistics logistics = logisticsService.getLogisticsById(lid);
            request.setAttribute("logistics", logistics);
            request.getRequestDispatcher("/logistics_update.jsp").forward(request, response);
        } else {
            // 更新物流信息
            Logistics logistics = logisticsService.getLogisticsById(lid);
            logistics.setLogisticsCompany(logisticsCompany);
            logistics.setLogisticsNo(logisticsNo);
            logistics.setLogisticsStatus(logisticsStatus);
            logistics.setLogisticsInfo(logisticsInfo);
            logistics.setUpdateTime(new Date());

            logisticsService.updateLogistics(logistics);

            response.sendRedirect(request.getContextPath() + "/admin/order/list.jsp");
        }
    }

    public void getLogisticsByOid(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String oid = request.getParameter("oid");

        Logistics logistics = logisticsService.getLogisticsByOid(oid);

        if (logistics == null) {
            // 未找到物流信息，跳转到添加页面
            response.sendRedirect(request.getContextPath() + "/logistics?method=addLogistics&oid=" + oid);
        } else {
            // 找到物流信息，跳转到详情页面
            request.setAttribute("logistics", logistics);
            request.getRequestDispatcher("/logistics_info.jsp").forward(request, response);
        }
    }
}