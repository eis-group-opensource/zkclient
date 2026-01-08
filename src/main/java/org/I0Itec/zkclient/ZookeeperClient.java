package org.I0Itec.zkclient;

import org.I0Itec.zkclient.exception.ZkException;
import org.I0Itec.zkclient.exception.ZkInterruptedException;
import org.I0Itec.zkclient.exception.ZkTimeoutException;
import org.I0Itec.zkclient.serialize.ZkSerializer;
import org.apache.zookeeper.*;
import org.apache.zookeeper.data.ACL;
import org.apache.zookeeper.data.Stat;

import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/**
 * Interface for {@link ZkClient} library
 */
public interface ZookeeperClient {
    void setZkSerializer(ZkSerializer zkSerializer);

    List<String> subscribeChildChanges(String path, IZkChildListener listener);

    void unsubscribeChildChanges(String path, IZkChildListener childListener);

    void subscribeDataChanges(String path, IZkDataListener listener);

    void unsubscribeDataChanges(String path, IZkDataListener dataListener);

    void subscribeStateChanges(IZkStateListener listener);

    void unsubscribeStateChanges(IZkStateListener stateListener);

    void unsubscribeAll();

    void createPersistent(String path) throws ZkInterruptedException, IllegalArgumentException, ZkException, RuntimeException;

    void createPersistent(String path, boolean createParents) throws ZkInterruptedException, IllegalArgumentException, ZkException, RuntimeException;

    void createPersistent(String path, boolean createParents, List<ACL> acl) throws ZkInterruptedException, IllegalArgumentException, ZkException, RuntimeException;

    void setAcl(String path, List<ACL> acl) throws ZkException;

    Map.Entry<List<ACL>, Stat> getAcl(String path) throws ZkException;

    void createPersistent(String path, Object data) throws ZkInterruptedException, IllegalArgumentException, ZkException, RuntimeException;

    void createPersistent(String path, Object data, List<ACL> acl);

    String createPersistentSequential(String path, Object data) throws ZkInterruptedException, IllegalArgumentException, ZkException, RuntimeException;

    String createPersistentSequential(String path, Object data, List<ACL> acl) throws ZkInterruptedException, IllegalArgumentException, ZkException, RuntimeException;

    void createEphemeral(String path) throws ZkInterruptedException, IllegalArgumentException, ZkException, RuntimeException;

    void createEphemeral(String path, List<ACL> acl) throws ZkInterruptedException, IllegalArgumentException, ZkException, RuntimeException;

    String create(String path, Object data, CreateMode mode) throws ZkInterruptedException, IllegalArgumentException, ZkException, RuntimeException;

    String create(String path, Object data, List<ACL> acl, CreateMode mode);

    String create(String path, Object data, List<ACL> acl, CreateMode mode, Stat stat, long ttl);

    void createEphemeral(String path, Object data) throws ZkInterruptedException, IllegalArgumentException, ZkException, RuntimeException;

    void createEphemeral(String path, Object data, List<ACL> acl) throws ZkInterruptedException, IllegalArgumentException, ZkException, RuntimeException;

    String createEphemeralSequential(String path, Object data) throws ZkInterruptedException, IllegalArgumentException, ZkException, RuntimeException;

    String createEphemeralSequential(String path, Object data, List<ACL> acl) throws ZkInterruptedException, IllegalArgumentException, ZkException, RuntimeException;

    void process(WatchedEvent event);

    List<String> getChildren(String path);

    int countChildren(String path);

    boolean exists(String path, IZkDataListener listener);

    boolean exists(String path);

    boolean deleteRecursive(String path);

    boolean waitUntilExists(String path, TimeUnit timeUnit, long time) throws ZkInterruptedException;

    void showFolders(OutputStream output);

    void waitUntilConnected() throws ZkInterruptedException;

    boolean waitUntilConnected(long time, TimeUnit timeUnit) throws ZkInterruptedException;

    boolean waitForKeeperState(Watcher.Event.KeeperState keeperState, long time, TimeUnit timeUnit) throws ZkInterruptedException;

    <T> T retryUntilConnected(Callable<T> callable) throws ZkInterruptedException, IllegalArgumentException, ZkException, RuntimeException;

    void setCurrentState(Watcher.Event.KeeperState currentState);

    ZkLock getEventLock();

    boolean delete(String path);

    boolean delete(String path, int version);

    <T> T readData(String path);

    <T> T readData(String path, boolean returnNullIfPathNotExists);

    <T> T readData(String path, Stat stat);

    void writeData(String path, Object object);

    <T> void updateDataSerialized(String path, DataUpdater<T> updater);

    void writeData(String path, Object datat, int expectedVersion);

    Stat writeDataReturnStat(String path, Object data, int expectedVersion);

    void watchForData(String path);

    List<String> watchForChilds(String path);

    void addAuthInfo(String scheme, byte[] auth);

    void connect(long maxMsToWaitUntilConnected, Watcher watcher) throws ZkInterruptedException, ZkTimeoutException, IllegalStateException;

    long getCreationTime(String path);

    void close() throws ZkInterruptedException;

    void setShutdownTrigger(boolean triggerState);

    boolean getShutdownTrigger();

    int numberOfListeners();

    List<OpResult> multi(Iterable<Op> ops) throws ZkException;

}
