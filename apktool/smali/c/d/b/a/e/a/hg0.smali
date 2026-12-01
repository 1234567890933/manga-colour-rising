.class public final Lc/d/b/a/e/a/hg0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/se0;


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/md;

.field public final b:Lc/d/b/a/e/a/i50;

.field public final c:Lc/d/b/a/e/a/p40;

.field public final d:Landroid/content/Context;

.field public final e:Lc/d/b/a/e/a/wf1;

.field public final f:Lc/d/b/a/e/a/tm;

.field public final g:Lc/d/b/a/e/a/mg1;

.field public h:Z

.field public i:Z

.field public j:Z

.field public final k:Lc/d/b/a/e/a/id;

.field public final l:Lc/d/b/a/e/a/jd;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/id;Lc/d/b/a/e/a/jd;Lc/d/b/a/e/a/md;Lc/d/b/a/e/a/i50;Lc/d/b/a/e/a/p40;Landroid/content/Context;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/mg1;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/hg0;->h:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/hg0;->i:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/hg0;->j:Z

    iput-object p1, p0, Lc/d/b/a/e/a/hg0;->k:Lc/d/b/a/e/a/id;

    iput-object p2, p0, Lc/d/b/a/e/a/hg0;->l:Lc/d/b/a/e/a/jd;

    iput-object p3, p0, Lc/d/b/a/e/a/hg0;->a:Lc/d/b/a/e/a/md;

    iput-object p4, p0, Lc/d/b/a/e/a/hg0;->b:Lc/d/b/a/e/a/i50;

    iput-object p5, p0, Lc/d/b/a/e/a/hg0;->c:Lc/d/b/a/e/a/p40;

    iput-object p6, p0, Lc/d/b/a/e/a/hg0;->d:Landroid/content/Context;

    iput-object p7, p0, Lc/d/b/a/e/a/hg0;->e:Lc/d/b/a/e/a/wf1;

    iput-object p8, p0, Lc/d/b/a/e/a/hg0;->f:Lc/d/b/a/e/a/tm;

    iput-object p9, p0, Lc/d/b/a/e/a/hg0;->g:Lc/d/b/a/e/a/mg1;

    return-void
.end method

.method public static final v(Ljava/util/Map;)Ljava/util/HashMap;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;)",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    monitor-enter p0

    :try_start_0
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method


# virtual methods
.method public final A()V
    .locals 0

    return-void
.end method

.method public final a(Landroid/view/View;Landroid/view/MotionEvent;Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public final b(Landroid/view/View;Ljava/util/Map;Ljava/util/Map;Landroid/view/View$OnTouchListener;Landroid/view/View$OnClickListener;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;",
            "Landroid/view/View$OnTouchListener;",
            "Landroid/view/View$OnClickListener;",
            ")V"
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance p4, Lc/d/b/a/c/b;

    invoke-direct {p4, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 2
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->e:Lc/d/b/a/e/a/wf1;

    iget-object p1, p1, Lc/d/b/a/e/a/wf1;->e0:Lorg/json/JSONObject;

    sget-object p5, Lc/d/b/a/e/a/w2;->V0:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v0, p5}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Ljava/lang/Boolean;

    invoke-virtual {p5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p5

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p5, :cond_e

    invoke-virtual {p1}, Lorg/json/JSONObject;->length()I

    move-result p5

    if-nez p5, :cond_0

    goto/16 :goto_5

    :cond_0
    if-nez p2, :cond_1

    new-instance p5, Ljava/util/HashMap;

    invoke-direct {p5}, Ljava/util/HashMap;-><init>()V

    goto :goto_0

    :cond_1
    move-object p5, p2

    :goto_0
    if-nez p3, :cond_2

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    goto :goto_1

    :cond_2
    move-object v2, p3

    :goto_1
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {v3, p5}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    invoke-virtual {p1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object p5

    :catch_0
    :cond_3
    :goto_2
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v4

    if-eqz v4, :cond_3

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/ref/WeakReference;

    if-nez v5, :cond_5

    :cond_4
    :goto_3
    move v0, v1

    goto/16 :goto_5

    :cond_5
    invoke-virtual {v5}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_6

    goto :goto_3

    :cond_6
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    sget-object v6, Lc/d/b/a/e/a/w2;->W0:Lc/d/b/a/e/a/o2;

    .line 5
    sget-object v7, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v7, v7, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v7, v6}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_c

    const-string v6, "3010"

    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_c

    iget-object v2, p0, Lc/d/b/a/e/a/hg0;->a:Lc/d/b/a/e/a/md;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_2

    const/4 v5, 0x0

    if-eqz v2, :cond_7

    :try_start_1
    invoke-interface {v2}, Lc/d/b/a/e/a/md;->l()Lc/d/b/a/c/a;

    move-result-object v2
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_4

    :cond_7
    :try_start_2
    iget-object v2, p0, Lc/d/b/a/e/a/hg0;->k:Lc/d/b/a/e/a/id;
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    if-eqz v2, :cond_8

    :try_start_3
    invoke-virtual {v2}, Lc/d/b/a/e/a/id;->R2()Lc/d/b/a/c/a;

    move-result-object v2
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_4

    :cond_8
    :try_start_4
    iget-object v2, p0, Lc/d/b/a/e/a/hg0;->l:Lc/d/b/a/e/a/jd;
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_2

    if-eqz v2, :cond_9

    :try_start_5
    invoke-virtual {v2}, Lc/d/b/a/e/a/jd;->q()Lc/d/b/a/c/a;

    move-result-object v2
    :try_end_5
    .catch Landroid/os/RemoteException; {:try_start_5 .. :try_end_5} :catch_1

    goto :goto_4

    :cond_9
    move-object v2, v5

    :goto_4
    if-eqz v2, :cond_a

    :try_start_6
    invoke-static {v2}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v5
    :try_end_6
    .catch Ljava/lang/IllegalArgumentException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Landroid/os/RemoteException; {:try_start_6 .. :try_end_6} :catch_2

    :catch_1
    :cond_a
    if-nez v5, :cond_b

    goto :goto_3

    :cond_b
    :try_start_7
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5
    :try_end_7
    .catch Landroid/os/RemoteException; {:try_start_7 .. :try_end_7} :catch_2

    :cond_c
    :try_start_8
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-static {v4, v2}, Lc/d/b/a/a/v/b/h0;->a(Lorg/json/JSONArray;Ljava/util/List;)Ljava/util/List;

    .line 7
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 8
    iget-object v4, p0, Lc/d/b/a/e/a/hg0;->d:Landroid/content/Context;

    invoke-virtual {v4}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v4

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :catchall_0
    :cond_d
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;
    :try_end_8
    .catch Lorg/json/JSONException; {:try_start_8 .. :try_end_8} :catch_0
    .catch Landroid/os/RemoteException; {:try_start_8 .. :try_end_8} :catch_2

    :try_start_9
    invoke-static {v6, v1, v4}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v6
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    if-eqz v6, :cond_d

    goto/16 :goto_2

    :cond_e
    :goto_5
    :try_start_a
    iput-boolean v0, p0, Lc/d/b/a/e/a/hg0;->j:Z

    invoke-static {p2}, Lc/d/b/a/e/a/hg0;->v(Ljava/util/Map;)Ljava/util/HashMap;

    move-result-object p1

    invoke-static {p3}, Lc/d/b/a/e/a/hg0;->v(Ljava/util/Map;)Ljava/util/HashMap;

    move-result-object p2

    iget-object p3, p0, Lc/d/b/a/e/a/hg0;->a:Lc/d/b/a/e/a/md;

    if-eqz p3, :cond_f

    .line 9
    new-instance p5, Lc/d/b/a/c/b;

    invoke-direct {p5, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    new-instance p1, Lc/d/b/a/c/b;

    invoke-direct {p1, p2}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 10
    invoke-interface {p3, p4, p5, p1}, Lc/d/b/a/e/a/md;->l1(Lc/d/b/a/c/a;Lc/d/b/a/c/a;Lc/d/b/a/c/a;)V

    return-void

    :cond_f
    iget-object p3, p0, Lc/d/b/a/e/a/hg0;->k:Lc/d/b/a/e/a/id;

    const/16 p5, 0x16

    if-eqz p3, :cond_10

    .line 11
    new-instance v0, Lc/d/b/a/c/b;

    invoke-direct {v0, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    new-instance p1, Lc/d/b/a/c/b;

    invoke-direct {p1, p2}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 12
    invoke-virtual {p3}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object p2

    invoke-static {p2, p4}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    invoke-static {p2, v0}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    invoke-virtual {p3, p5, p2}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V

    .line 13
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->k:Lc/d/b/a/e/a/id;

    .line 14
    invoke-virtual {p1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object p2

    invoke-static {p2, p4}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/16 p3, 0xc

    invoke-virtual {p1, p3, p2}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V

    return-void

    .line 15
    :cond_10
    iget-object p3, p0, Lc/d/b/a/e/a/hg0;->l:Lc/d/b/a/e/a/jd;

    if-eqz p3, :cond_11

    .line 16
    new-instance v0, Lc/d/b/a/c/b;

    invoke-direct {v0, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    new-instance p1, Lc/d/b/a/c/b;

    invoke-direct {p1, p2}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 17
    invoke-virtual {p3}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object p2

    invoke-static {p2, p4}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    invoke-static {p2, v0}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    invoke-virtual {p3, p5, p2}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V

    .line 18
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->l:Lc/d/b/a/e/a/jd;

    .line 19
    invoke-virtual {p1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object p2

    invoke-static {p2, p4}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/16 p3, 0xa

    invoke-virtual {p1, p3, p2}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V
    :try_end_a
    .catch Landroid/os/RemoteException; {:try_start_a .. :try_end_a} :catch_2

    :cond_11
    return-void

    :catch_2
    move-exception p1

    const-string p2, "Failed to call trackView"

    .line 20
    invoke-static {p2, p1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final c(Landroid/view/View;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance p2, Lc/d/b/a/c/b;

    invoke-direct {p2, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 2
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->a:Lc/d/b/a/e/a/md;

    if-eqz p1, :cond_0

    invoke-interface {p1, p2}, Lc/d/b/a/e/a/md;->o2(Lc/d/b/a/c/a;)V

    return-void

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->k:Lc/d/b/a/e/a/id;

    if-eqz p1, :cond_1

    .line 3
    invoke-virtual {p1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, p2}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/16 p2, 0x10

    invoke-virtual {p1, p2, v0}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V

    return-void

    .line 4
    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->l:Lc/d/b/a/e/a/jd;

    if-eqz p1, :cond_2

    .line 5
    invoke-virtual {p1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, p2}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/16 p2, 0xe

    invoke-virtual {p1, p2, v0}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_2
    return-void

    :catch_0
    move-exception p1

    const-string p2, "Failed to call untrackView"

    .line 6
    invoke-static {p2, p1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final d(Landroid/view/View;Landroid/view/View;Ljava/util/Map;Ljava/util/Map;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Landroid/view/View;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;Z)V"
        }
    .end annotation

    iget-boolean p2, p0, Lc/d/b/a/e/a/hg0;->i:Z

    if-eqz p2, :cond_0

    iget-object p2, p0, Lc/d/b/a/e/a/hg0;->e:Lc/d/b/a/e/a/wf1;

    iget-boolean p2, p2, Lc/d/b/a/e/a/wf1;->G:Z

    if-eqz p2, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/hg0;->u(Landroid/view/View;)V

    return-void
.end method

.method public final e(Landroid/view/View;Ljava/util/Map;Ljava/util/Map;)Lorg/json/JSONObject;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;)",
            "Lorg/json/JSONObject;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public final f()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/hg0;->e:Lc/d/b/a/e/a/wf1;

    iget-boolean v0, v0, Lc/d/b/a/e/a/wf1;->G:Z

    return v0
.end method

.method public final g()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/hg0;->i:Z

    return-void
.end method

.method public final h(Lc/d/b/a/e/a/j0;)V
    .locals 0

    const-string p1, "Mute This Ad is not supported for 3rd party ads"

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void
.end method

.method public final i(Landroid/view/View;Ljava/util/Map;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;)V"
        }
    .end annotation

    :try_start_0
    iget-boolean p1, p0, Lc/d/b/a/e/a/hg0;->h:Z

    if-nez p1, :cond_0

    .line 1
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p1, p1, Lc/d/b/a/a/v/u;->m:Lc/d/b/a/a/v/b/o;

    .line 2
    iget-object p2, p0, Lc/d/b/a/e/a/hg0;->d:Landroid/content/Context;

    iget-object p3, p0, Lc/d/b/a/e/a/hg0;->f:Lc/d/b/a/e/a/tm;

    iget-object p3, p3, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    iget-object v0, p0, Lc/d/b/a/e/a/hg0;->e:Lc/d/b/a/e/a/wf1;

    iget-object v0, v0, Lc/d/b/a/e/a/wf1;->B:Lorg/json/JSONObject;

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/hg0;->g:Lc/d/b/a/e/a/mg1;

    iget-object v1, v1, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    invoke-virtual {p1, p2, p3, v0, v1}, Lc/d/b/a/a/v/b/o;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    iput-boolean p1, p0, Lc/d/b/a/e/a/hg0;->h:Z

    :cond_0
    iget-boolean p1, p0, Lc/d/b/a/e/a/hg0;->j:Z

    if-nez p1, :cond_1

    return-void

    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->a:Lc/d/b/a/e/a/md;

    if-eqz p1, :cond_3

    invoke-interface {p1}, Lc/d/b/a/e/a/md;->o()Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->a:Lc/d/b/a/e/a/md;

    invoke-interface {p1}, Lc/d/b/a/e/a/md;->y()V

    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->b:Lc/d/b/a/e/a/i50;

    invoke-virtual {p1}, Lc/d/b/a/e/a/i50;->zza()V

    return-void

    :cond_3
    :goto_0
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->k:Lc/d/b/a/e/a/id;

    const/4 p2, 0x1

    const/4 p3, 0x0

    if-eqz p1, :cond_6

    .line 3
    invoke-virtual {p1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    const/16 v1, 0xd

    invoke-virtual {p1, v1, v0}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object p1

    .line 4
    sget-object v0, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    if-eqz v0, :cond_4

    move v0, p2

    goto :goto_1

    :cond_4
    move v0, p3

    .line 5
    :goto_1
    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V

    if-eqz v0, :cond_5

    goto :goto_2

    .line 6
    :cond_5
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->k:Lc/d/b/a/e/a/id;

    .line 7
    invoke-virtual {p1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object p2

    const/16 p3, 0xa

    invoke-virtual {p1, p3, p2}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V

    .line 8
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->b:Lc/d/b/a/e/a/i50;

    invoke-virtual {p1}, Lc/d/b/a/e/a/i50;->zza()V

    return-void

    :cond_6
    :goto_2
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->l:Lc/d/b/a/e/a/jd;

    if-eqz p1, :cond_8

    .line 9
    invoke-virtual {p1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    const/16 v1, 0xb

    invoke-virtual {p1, v1, v0}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object p1

    .line 10
    sget-object v0, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_3

    :cond_7
    move p2, p3

    .line 11
    :goto_3
    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V

    if-nez p2, :cond_8

    .line 12
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->l:Lc/d/b/a/e/a/jd;

    .line 13
    invoke-virtual {p1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object p2

    const/16 p3, 0x8

    invoke-virtual {p1, p3, p2}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V

    .line 14
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->b:Lc/d/b/a/e/a/i50;

    invoke-virtual {p1}, Lc/d/b/a/e/a/i50;->zza()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_8
    return-void

    :catch_0
    move-exception p1

    const-string p2, "Failed to call recordImpression"

    invoke-static {p2, p1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final i0(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final j(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public final k(Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public final l(Landroid/os/Bundle;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final m()V
    .locals 0

    return-void
.end method

.method public final n()V
    .locals 0

    return-void
.end method

.method public final o(Lc/d/b/a/e/a/w6;)V
    .locals 0

    return-void
.end method

.method public final p(Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public final q()V
    .locals 0

    return-void
.end method

.method public final r()V
    .locals 1

    const/4 v0, 0x0

    throw v0
.end method

.method public final s(Landroid/view/View;Ljava/util/Map;Ljava/util/Map;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;Z)V"
        }
    .end annotation

    iget-boolean p2, p0, Lc/d/b/a/e/a/hg0;->i:Z

    if-nez p2, :cond_0

    const-string p1, "Custom click reporting for 3p ads failed. enableCustomClickGesture is not set."

    :goto_0
    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object p2, p0, Lc/d/b/a/e/a/hg0;->e:Lc/d/b/a/e/a/wf1;

    iget-boolean p2, p2, Lc/d/b/a/e/a/wf1;->G:Z

    if-nez p2, :cond_1

    const-string p1, "Custom click reporting for 3p ads failed. Ad unit id not in allow list."

    goto :goto_0

    :cond_1
    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/hg0;->u(Landroid/view/View;)V

    return-void
.end method

.method public final t(Lc/d/b/a/e/a/l0;)V
    .locals 0

    const-string p1, "Mute This Ad is not supported for 3rd party ads"

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void
.end method

.method public final u(Landroid/view/View;)V
    .locals 6

    sget-object v0, Lc/d/b/a/e/a/o40;->a:Lc/d/b/a/e/a/p80;

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/hg0;->a:Lc/d/b/a/e/a/md;

    if-eqz v1, :cond_0

    invoke-interface {v1}, Lc/d/b/a/e/a/md;->q()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/hg0;->a:Lc/d/b/a/e/a/md;

    .line 1
    new-instance v2, Lc/d/b/a/c/b;

    invoke-direct {v2, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 2
    invoke-interface {v1, v2}, Lc/d/b/a/e/a/md;->R(Lc/d/b/a/c/a;)V

    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->c:Lc/d/b/a/e/a/p40;

    .line 3
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    return-void

    .line 4
    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/hg0;->k:Lc/d/b/a/e/a/id;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_2

    .line 5
    invoke-virtual {v1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v4

    const/16 v5, 0xe

    invoke-virtual {v1, v5, v4}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v1

    .line 6
    sget-object v4, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v4

    if-eqz v4, :cond_1

    move v4, v2

    goto :goto_0

    :cond_1
    move v4, v3

    .line 7
    :goto_0
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    if-nez v4, :cond_2

    .line 8
    iget-object v1, p0, Lc/d/b/a/e/a/hg0;->k:Lc/d/b/a/e/a/id;

    .line 9
    new-instance v2, Lc/d/b/a/c/b;

    invoke-direct {v2, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 10
    invoke-virtual {v1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object p1

    invoke-static {p1, v2}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/16 v2, 0xb

    invoke-virtual {v1, v2, p1}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V

    .line 11
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->c:Lc/d/b/a/e/a/p40;

    .line 12
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    return-void

    .line 13
    :cond_2
    iget-object v1, p0, Lc/d/b/a/e/a/hg0;->l:Lc/d/b/a/e/a/jd;

    if-eqz v1, :cond_4

    .line 14
    invoke-virtual {v1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v4

    const/16 v5, 0xc

    invoke-virtual {v1, v5, v4}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v1

    .line 15
    sget-object v4, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v4

    if-eqz v4, :cond_3

    goto :goto_1

    :cond_3
    move v2, v3

    .line 16
    :goto_1
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    if-nez v2, :cond_4

    .line 17
    iget-object v1, p0, Lc/d/b/a/e/a/hg0;->l:Lc/d/b/a/e/a/jd;

    .line 18
    new-instance v2, Lc/d/b/a/c/b;

    invoke-direct {v2, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 19
    invoke-virtual {v1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object p1

    invoke-static {p1, v2}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/16 v2, 0x9

    invoke-virtual {v1, v2, p1}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V

    .line 20
    iget-object p1, p0, Lc/d/b/a/e/a/hg0;->c:Lc/d/b/a/e/a/p40;

    .line 21
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_4
    return-void

    :catch_0
    move-exception p1

    const-string v0, "Failed to call handleClick"

    .line 22
    invoke-static {v0, p1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
