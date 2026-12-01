.class public Lc/b/a/m/l;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/m/l$b;
    }
.end annotation


# static fields
.field public static final g:Lc/b/a/m/l$b;


# instance fields
.field public volatile b:Lc/b/a/h;

.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/app/FragmentManager;",
            "Lc/b/a/m/k;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lb/m/b/c0;",
            "Lc/b/a/m/o;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Landroid/os/Handler;

.field public final f:Lc/b/a/m/l$b;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/b/a/m/l$a;

    invoke-direct {v0}, Lc/b/a/m/l$a;-><init>()V

    sput-object v0, Lc/b/a/m/l;->g:Lc/b/a/m/l$b;

    return-void
.end method

.method public constructor <init>(Lc/b/a/m/l$b;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lc/b/a/m/l;->c:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lc/b/a/m/l;->d:Ljava/util/Map;

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, Lc/b/a/m/l;->g:Lc/b/a/m/l$b;

    :goto_0
    iput-object p1, p0, Lc/b/a/m/l;->f:Lc/b/a/m/l$b;

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object p1, p0, Lc/b/a/m/l;->e:Landroid/os/Handler;

    return-void
.end method

.method public static a(Landroid/content/Context;)Landroid/app/Activity;
    .locals 1

    instance-of v0, p0, Landroid/app/Activity;

    if-eqz v0, :cond_0

    check-cast p0, Landroid/app/Activity;

    return-object p0

    :cond_0
    instance-of v0, p0, Landroid/content/ContextWrapper;

    if-eqz v0, :cond_1

    check-cast p0, Landroid/content/ContextWrapper;

    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, Lc/b/a/m/l;->a(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static f(Landroid/content/Context;)Z
    .locals 0

    invoke-static {p0}, Lc/b/a/m/l;->a(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method


# virtual methods
.method public b(Landroid/content/Context;)Lc/b/a/h;
    .locals 5

    if-eqz p1, :cond_8

    invoke-static {}, Lc/b/a/r/j;->h()Z

    move-result v0

    if-eqz v0, :cond_5

    instance-of v0, p1, Landroid/app/Application;

    if-nez v0, :cond_5

    instance-of v0, p1, Lb/m/b/p;

    if-eqz v0, :cond_0

    check-cast p1, Lb/m/b/p;

    invoke-virtual {p0, p1}, Lc/b/a/m/l;->c(Lb/m/b/p;)Lc/b/a/h;

    move-result-object p1

    return-object p1

    :cond_0
    instance-of v0, p1, Landroid/app/Activity;

    if-eqz v0, :cond_4

    check-cast p1, Landroid/app/Activity;

    .line 1
    invoke-static {}, Lc/b/a/r/j;->g()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p0, p1}, Lc/b/a/m/l;->b(Landroid/content/Context;)Lc/b/a/h;

    move-result-object p1

    goto :goto_0

    .line 2
    :cond_1
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-nez v0, :cond_3

    .line 3
    invoke-virtual {p1}, Landroid/app/Activity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {p1}, Lc/b/a/m/l;->f(Landroid/content/Context;)Z

    move-result v2

    .line 4
    invoke-virtual {p0, v0, v1, v2}, Lc/b/a/m/l;->d(Landroid/app/FragmentManager;Landroid/app/Fragment;Z)Lc/b/a/m/k;

    move-result-object v0

    .line 5
    iget-object v1, v0, Lc/b/a/m/k;->e:Lc/b/a/h;

    if-nez v1, :cond_2

    .line 6
    invoke-static {p1}, Lc/b/a/b;->b(Landroid/content/Context;)Lc/b/a/b;

    move-result-object v1

    iget-object v2, p0, Lc/b/a/m/l;->f:Lc/b/a/m/l$b;

    .line 7
    iget-object v3, v0, Lc/b/a/m/k;->b:Lc/b/a/m/a;

    .line 8
    iget-object v4, v0, Lc/b/a/m/k;->c:Lc/b/a/m/m;

    .line 9
    check-cast v2, Lc/b/a/m/l$a;

    .line 10
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lc/b/a/h;

    invoke-direct {v2, v1, v3, v4, p1}, Lc/b/a/h;-><init>(Lc/b/a/b;Lc/b/a/m/h;Lc/b/a/m/m;Landroid/content/Context;)V

    .line 11
    iput-object v2, v0, Lc/b/a/m/k;->e:Lc/b/a/h;

    move-object p1, v2

    goto :goto_0

    :cond_2
    move-object p1, v1

    :goto_0
    return-object p1

    .line 12
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "You cannot start a load for a destroyed activity"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 13
    :cond_4
    instance-of v0, p1, Landroid/content/ContextWrapper;

    if-eqz v0, :cond_5

    move-object v0, p1

    check-cast v0, Landroid/content/ContextWrapper;

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    if-eqz v1, :cond_5

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p0, p1}, Lc/b/a/m/l;->b(Landroid/content/Context;)Lc/b/a/h;

    move-result-object p1

    return-object p1

    .line 14
    :cond_5
    iget-object v0, p0, Lc/b/a/m/l;->b:Lc/b/a/h;

    if-nez v0, :cond_7

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/b/a/m/l;->b:Lc/b/a/h;

    if-nez v0, :cond_6

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lc/b/a/b;->b(Landroid/content/Context;)Lc/b/a/b;

    move-result-object v0

    iget-object v1, p0, Lc/b/a/m/l;->f:Lc/b/a/m/l$b;

    new-instance v2, Lc/b/a/m/b;

    invoke-direct {v2}, Lc/b/a/m/b;-><init>()V

    new-instance v3, Lc/b/a/m/g;

    invoke-direct {v3}, Lc/b/a/m/g;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    check-cast v1, Lc/b/a/m/l$a;

    .line 15
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lc/b/a/h;

    invoke-direct {v1, v0, v2, v3, p1}, Lc/b/a/h;-><init>(Lc/b/a/b;Lc/b/a/m/h;Lc/b/a/m/m;Landroid/content/Context;)V

    .line 16
    iput-object v1, p0, Lc/b/a/m/l;->b:Lc/b/a/h;

    :cond_6
    monitor-exit p0

    goto :goto_1

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_7
    :goto_1
    iget-object p1, p0, Lc/b/a/m/l;->b:Lc/b/a/h;

    return-object p1

    .line 17
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "You cannot start a load on a null Context"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public c(Lb/m/b/p;)Lc/b/a/h;
    .locals 5

    invoke-static {}, Lc/b/a/r/j;->g()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p0, p1}, Lc/b/a/m/l;->b(Landroid/content/Context;)Lc/b/a/h;

    move-result-object p1

    return-object p1

    .line 1
    :cond_0
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-nez v0, :cond_2

    .line 2
    invoke-virtual {p1}, Lb/m/b/p;->p()Lb/m/b/c0;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {p1}, Lc/b/a/m/l;->f(Landroid/content/Context;)Z

    move-result v2

    .line 3
    invoke-virtual {p0, v0, v1, v2}, Lc/b/a/m/l;->e(Lb/m/b/c0;Lb/m/b/m;Z)Lc/b/a/m/o;

    move-result-object v0

    .line 4
    iget-object v1, v0, Lc/b/a/m/o;->Y:Lc/b/a/h;

    if-nez v1, :cond_1

    .line 5
    invoke-static {p1}, Lc/b/a/b;->b(Landroid/content/Context;)Lc/b/a/b;

    move-result-object v1

    iget-object v2, p0, Lc/b/a/m/l;->f:Lc/b/a/m/l$b;

    .line 6
    iget-object v3, v0, Lc/b/a/m/o;->U:Lc/b/a/m/a;

    .line 7
    iget-object v4, v0, Lc/b/a/m/o;->V:Lc/b/a/m/m;

    .line 8
    check-cast v2, Lc/b/a/m/l$a;

    .line 9
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lc/b/a/h;

    invoke-direct {v2, v1, v3, v4, p1}, Lc/b/a/h;-><init>(Lc/b/a/b;Lc/b/a/m/h;Lc/b/a/m/m;Landroid/content/Context;)V

    .line 10
    iput-object v2, v0, Lc/b/a/m/o;->Y:Lc/b/a/h;

    move-object v1, v2

    :cond_1
    return-object v1

    .line 11
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "You cannot start a load for a destroyed activity"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final d(Landroid/app/FragmentManager;Landroid/app/Fragment;Z)Lc/b/a/m/k;
    .locals 3

    const-string v0, "com.bumptech.glide.manager"

    invoke-virtual {p1, v0}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v1

    check-cast v1, Lc/b/a/m/k;

    if-nez v1, :cond_2

    iget-object v1, p0, Lc/b/a/m/l;->c:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/b/a/m/k;

    if-nez v1, :cond_2

    new-instance v1, Lc/b/a/m/k;

    invoke-direct {v1}, Lc/b/a/m/k;-><init>()V

    .line 1
    iput-object p2, v1, Lc/b/a/m/k;->g:Landroid/app/Fragment;

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Landroid/app/Fragment;->getActivity()Landroid/app/Activity;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {p2}, Landroid/app/Fragment;->getActivity()Landroid/app/Activity;

    move-result-object p2

    invoke-virtual {v1, p2}, Lc/b/a/m/k;->a(Landroid/app/Activity;)V

    :cond_0
    if-eqz p3, :cond_1

    .line 2
    iget-object p2, v1, Lc/b/a/m/k;->b:Lc/b/a/m/a;

    .line 3
    invoke-virtual {p2}, Lc/b/a/m/a;->d()V

    :cond_1
    iget-object p2, p0, Lc/b/a/m/l;->c:Ljava/util/Map;

    invoke-interface {p2, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object p2

    invoke-virtual {p2, v1, v0}, Landroid/app/FragmentTransaction;->add(Landroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    move-result-object p2

    invoke-virtual {p2}, Landroid/app/FragmentTransaction;->commitAllowingStateLoss()I

    iget-object p2, p0, Lc/b/a/m/l;->e:Landroid/os/Handler;

    const/4 p3, 0x1

    invoke-virtual {p2, p3, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_2
    return-object v1
.end method

.method public final e(Lb/m/b/c0;Lb/m/b/m;Z)Lc/b/a/m/o;
    .locals 4

    const-string v0, "com.bumptech.glide.manager"

    invoke-virtual {p1, v0}, Lb/m/b/c0;->I(Ljava/lang/String;)Lb/m/b/m;

    move-result-object v1

    check-cast v1, Lc/b/a/m/o;

    if-nez v1, :cond_5

    iget-object v1, p0, Lc/b/a/m/l;->d:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/b/a/m/o;

    if-nez v1, :cond_5

    new-instance v1, Lc/b/a/m/o;

    invoke-direct {v1}, Lc/b/a/m/o;-><init>()V

    .line 1
    iput-object p2, v1, Lc/b/a/m/o;->Z:Lb/m/b/m;

    if-eqz p2, :cond_3

    invoke-virtual {p2}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v2

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    move-object v2, p2

    .line 2
    :goto_0
    iget-object v3, v2, Lb/m/b/m;->v:Lb/m/b/m;

    if-eqz v3, :cond_1

    move-object v2, v3

    goto :goto_0

    .line 3
    :cond_1
    iget-object v2, v2, Lb/m/b/m;->s:Lb/m/b/c0;

    if-nez v2, :cond_2

    goto :goto_1

    .line 4
    :cond_2
    invoke-virtual {p2}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {v1, p2, v2}, Lc/b/a/m/o;->z0(Landroid/content/Context;Lb/m/b/c0;)V

    :cond_3
    :goto_1
    if-eqz p3, :cond_4

    .line 5
    iget-object p2, v1, Lc/b/a/m/o;->U:Lc/b/a/m/a;

    .line 6
    invoke-virtual {p2}, Lc/b/a/m/a;->d()V

    :cond_4
    iget-object p2, p0, Lc/b/a/m/l;->d:Ljava/util/Map;

    invoke-interface {p2, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    new-instance p2, Lb/m/b/a;

    invoke-direct {p2, p1}, Lb/m/b/a;-><init>(Lb/m/b/c0;)V

    const/4 p3, 0x0

    const/4 v2, 0x1

    .line 8
    invoke-virtual {p2, p3, v1, v0, v2}, Lb/m/b/a;->d(ILb/m/b/m;Ljava/lang/String;I)V

    .line 9
    invoke-virtual {p2, v2}, Lb/m/b/a;->g(Z)I

    .line 10
    iget-object p2, p0, Lc/b/a/m/l;->e:Landroid/os/Handler;

    const/4 p3, 0x2

    invoke-virtual {p2, p3, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_5
    return-object v1
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 5

    iget v0, p1, Landroid/os/Message;->what:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_1

    const/4 v3, 0x2

    if-eq v0, v3, :cond_0

    const/4 v2, 0x0

    move-object p1, v1

    goto :goto_1

    :cond_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lb/m/b/c0;

    iget-object p1, p0, Lc/b/a/m/l;->d:Ljava/util/Map;

    goto :goto_0

    :cond_1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Landroid/app/FragmentManager;

    iget-object p1, p0, Lc/b/a/m/l;->c:Ljava/util/Map;

    :goto_0
    invoke-interface {p1, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v4, v1

    move-object v1, p1

    move-object p1, v4

    :goto_1
    if-eqz v2, :cond_2

    if-nez v1, :cond_2

    const/4 v0, 0x5

    const-string v1, "RMRetriever"

    invoke-static {v1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Failed to remove expected request manager fragment, manager: "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    return v2
.end method
