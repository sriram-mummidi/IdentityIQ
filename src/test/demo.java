package test;

import sailpoint.api.ObjectAlreadyLockedException;
import sailpoint.api.SailPointContext;
import sailpoint.api.TaskManager;
import sailpoint.api.Workflower;
import sailpoint.connector.ExpiredPasswordException;
import sailpoint.object.*;
import sailpoint.tools.EmailException;
import sailpoint.tools.GeneralException;

import java.sql.Connection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class demo {
    public static void main(String[] args) throws GeneralException {
        SailPointContext context = new SailPointContext() {
            @Override
            public SailPointContext getContext() {
                return null;
            }

            @Override
            public void prepare() {

            }

            @Override
            public Connection getJdbcConnection() throws GeneralException {
                return null;
            }

            @Override
            public Connection getConnection() throws GeneralException {
                return null;
            }

            @Override
            public boolean isClosed() {
                return false;
            }

            @Override
            public void setUserName(String s) {

            }

            @Override
            public String getUserName() {
                return "";
            }

            @Override
            public void impersonate(Identity identity) {

            }

            @Override
            public void setScopeResults(boolean b) {

            }

            @Override
            public boolean getScopeResults() {
                return false;
            }

            @Override
            public Configuration getConfiguration() throws GeneralException {
                return null;
            }

            @Override
            public String encrypt(String s) throws GeneralException {
                return "";
            }

            @Override
            public String encrypt(String s, boolean b) throws GeneralException {
                return "";
            }

            @Override
            public String decrypt(String s) throws GeneralException {
                return "";
            }

            @Override
            public void sendEmailNotification(EmailTemplate emailTemplate, EmailOptions emailOptions) throws GeneralException, EmailException {

            }

            @Override
            public Identity authenticate(String s, String s1) throws GeneralException, ExpiredPasswordException {
                return null;
            }

            @Override
            public Identity authenticate(String s, Map<String, Object> map) throws GeneralException, ExpiredPasswordException {
                return null;
            }

            @Override
            public void setProperty(String s, Object o) {

            }

            @Override
            public Object getProperty(String s) {
                return null;
            }

            @Override
            public void startTransaction() throws GeneralException {

            }

            @Override
            public void commitTransaction() throws GeneralException {

            }

            @Override
            public void rollbackTransaction() throws GeneralException {

            }

            @Override
            public void close() throws GeneralException {

            }

            @Override
            public <T extends SailPointObject> T getObjectById(Class<T> aClass, String s) throws GeneralException {
                return null;
            }

            @Override
            public <T extends SailPointObject> T getObjectByName(Class<T> aClass, String s) throws GeneralException {
                return null;
            }

            @Override
            public <T extends SailPointObject> T lockObjectById(Class<T> aClass, String s, Map<String, Object> map) throws ObjectAlreadyLockedException, GeneralException {
                return null;
            }

            @Override
            public <T extends SailPointObject> T lockObjectByName(Class<T> aClass, String s, Map<String, Object> map) throws ObjectAlreadyLockedException, GeneralException {
                return null;
            }

            @Override
            public <T extends SailPointObject> void unlockObject(T t) throws GeneralException {

            }

            @Override
            public <T extends SailPointObject> T getUniqueObject(T t) throws GeneralException {
                return null;
            }

            @Override
            public <T extends SailPointObject> T getUniqueObject(Class<T> aClass, Filter filter) throws GeneralException {
                return null;
            }

            @Override
            public void saveObject(SailPointObject sailPointObject) throws GeneralException {

            }

            @Override
            public void importObject(SailPointObject sailPointObject) throws GeneralException {

            }

            @Override
            public void removeObject(SailPointObject sailPointObject) throws GeneralException {

            }

            @Override
            public <T extends SailPointObject> void removeObjects(Class<T> aClass, QueryOptions queryOptions) throws GeneralException {

            }

            @Override
            public <T extends SailPointObject> List<T> getObjects(Class<T> aClass) throws GeneralException {
                return List.of();
            }

            @Override
            public <T extends SailPointObject> List<T> getObjects(Class<T> aClass, QueryOptions queryOptions) throws GeneralException {
                return List.of();
            }

            @Override
            public int countObjects(Class aClass, QueryOptions queryOptions) throws GeneralException {
                return 0;
            }

            @Override
            public <T extends SailPointObject> Iterator<T> search(Class<T> aClass, QueryOptions queryOptions) throws GeneralException {
                return null;
            }

            @Override
            public <T extends SailPointObject> Iterator<Object[]> search(Class<T> aClass, QueryOptions queryOptions, String s) throws GeneralException {
                return null;
            }

            @Override
            public <T extends SailPointObject> Iterator<Object[]> search(Class<T> aClass, QueryOptions queryOptions, List<String> list) throws GeneralException {
                return null;
            }

            @Override
            public int update(String s, Map<String, Object> map) throws GeneralException {
                return 0;
            }

            @Override
            public Iterator search(String s, Map<String, Object> map, QueryOptions queryOptions) throws GeneralException {
                return null;
            }

            @Override
            public void attach(SailPointObject sailPointObject) throws GeneralException {

            }

            @Override
            public void decache(SailPointObject sailPointObject) throws GeneralException {

            }

            @Override
            public void decache() throws GeneralException {

            }

            @Override
            public void setPersistenceOptions(PersistenceOptions persistenceOptions) {

            }

            @Override
            public PersistenceOptions getPersistenceOptions() {
                return null;
            }

            @Override
            public void enableStatistics(boolean b) {

            }

            @Override
            public void printStatistics() {

            }

            @Override
            public void reconnect() throws GeneralException {

            }

            @Override
            public void clearHighLevelCache() throws GeneralException {

            }

            @Override
            public <T extends SailPointObject> T lockObject(Class<T> aClass, LockParameters lockParameters) throws GeneralException {
                return null;
            }

            @Override
            public <T extends SailPointObject> T getObject(Class<T> aClass, String s) throws GeneralException {
                return null;
            }

            @Override
            public Object runRule(Rule rule, Map<String, Object> map) throws GeneralException {
                return null;
            }

            @Override
            public Object runRule(Rule rule, Map<String, Object> map, List<Rule> list) throws GeneralException {
                return null;
            }

            @Override
            public Object runScript(Script script, Map<String, Object> map) throws GeneralException {
                return null;
            }

            @Override
            public Object runScript(Script script, Map<String, Object> map, List<Rule> list) throws GeneralException {
                return null;
            }

            @Override
            public Object getReferencedObject(String s, String s1, String s2) throws GeneralException {
                return null;
            }

            @Override
            public Object clone() throws CloneNotSupportedException {
                return null;
            }
        };


        //****Get all members of a role****//
        Bundle bundle = new Bundle();   //Have the bundle/role already
        String bundleId = bundle.getId();

        QueryOptions qo = new QueryOptions();
        Filter filter = Filter.eq("assignedRoles.id", bundleId);
        qo.addFilter(filter);

        List<Identity> listIden = context.getObjects(Identity.class, qo);
        for (int i = 0; i < listIden.size(); i++) { //loop through all the identities

        }


        //****Trigger a taskdefinition from rule****//
        TaskDefinition taskDefinition = new TaskDefinition();
        Attributes<String, Object> attributes = new Attributes<String, Object>();
        TaskManager taskManager = new TaskManager();
        TaskSchedule taskSchedule = taskManager.run(taskDefinition, attributes);
        TaskResult taskResult = taskManager.runWithResult(taskDefinition, attributes);


        //****Launch a workflow from rule****//
        Workflow workflow = new Workflow();
        Workflower workflower = new Workflower();
        WorkflowLaunch workflowLaunch = workflower.launch(workflow, "", null);


        //****Get the workitem status****//
        WorkItem workItem = new WorkItem();
        workItem.setState(WorkItem.State.Rejected);
        String state = workItem.getState().toString();


        EmailTemplate emailTemplate = new EmailTemplate();
        EmailOptions emailOptions = new EmailOptions();
        emailOptions.sendImmediate();

        context.sendEmailNotification(emailTemplate, emailOptions);


        Form form = new Form();




    }
}
