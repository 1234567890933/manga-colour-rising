.class public Lc/d/b/a/e/a/pr;
.super Landroid/webkit/WebViewClient;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us;


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# static fields
.field public static final synthetic B:I


# instance fields
.field public A:Landroid/view/View$OnAttachStateChangeListener;

.field public final b:Lc/d/b/a/e/a/ir;

.field public final c:Lc/d/b/a/e/a/yn2;

.field public final d:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/f8<",
            "-",
            "Lc/d/b/a/e/a/ir;",
            ">;>;>;"
        }
    .end annotation
.end field

.field public final e:Ljava/lang/Object;

.field public f:Lc/d/b/a/e/a/tr2;

.field public g:Lc/d/b/a/a/v/a/r;

.field public h:Lc/d/b/a/e/a/ss;

.field public i:Lc/d/b/a/e/a/ts;

.field public j:Lc/d/b/a/e/a/j7;

.field public k:Lc/d/b/a/e/a/l7;

.field public l:Z

.field public m:Z

.field public n:Z
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public o:Z
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public p:Z
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public q:Lc/d/b/a/a/v/a/y;

.field public final r:Lc/d/b/a/e/a/tf;

.field public s:Lc/d/b/a/a/v/d;

.field public t:Lc/d/b/a/e/a/of;

.field public u:Lc/d/b/a/e/a/yj;

.field public v:Z

.field public w:Z

.field public x:I

.field public y:Z

.field public final z:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/yn2;Z)V
    .locals 4

    new-instance v0, Lc/d/b/a/e/a/tf;

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->g0()Landroid/content/Context;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/h2;

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-direct {v2, v3}, Lc/d/b/a/e/a/h2;-><init>(Landroid/content/Context;)V

    invoke-direct {v0, p1, v1, v2}, Lc/d/b/a/e/a/tf;-><init>(Lc/d/b/a/e/a/ir;Landroid/content/Context;Lc/d/b/a/e/a/h2;)V

    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Lc/d/b/a/e/a/pr;->d:Ljava/util/HashMap;

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, Lc/d/b/a/e/a/pr;->e:Ljava/lang/Object;

    iput-object p2, p0, Lc/d/b/a/e/a/pr;->c:Lc/d/b/a/e/a/yn2;

    iput-object p1, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    iput-boolean p3, p0, Lc/d/b/a/e/a/pr;->n:Z

    iput-object v0, p0, Lc/d/b/a/e/a/pr;->r:Lc/d/b/a/e/a/tf;

    const/4 p1, 0x0

    iput-object p1, p0, Lc/d/b/a/e/a/pr;->t:Lc/d/b/a/e/a/of;

    new-instance p1, Ljava/util/HashSet;

    sget-object p2, Lc/d/b/a/e/a/w2;->j3:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object p3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p3, p3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {p3, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    const-string p3, ","

    invoke-virtual {p2, p3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    iput-object p1, p0, Lc/d/b/a/e/a/pr;->z:Ljava/util/HashSet;

    return-void
.end method

.method public static d()Landroid/webkit/WebResourceResponse;
    .locals 3

    sget-object v0, Lc/d/b/a/e/a/w2;->r0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Landroid/webkit/WebResourceResponse;

    new-instance v1, Ljava/io/ByteArrayInputStream;

    const/4 v2, 0x0

    new-array v2, v2, [B

    invoke-direct {v1, v2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    const-string v2, ""

    invoke-direct {v0, v2, v2, v1}, Landroid/webkit/WebResourceResponse;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/io/InputStream;)V

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method


# virtual methods
.method public final A(Ljava/lang/String;Ljava/util/Map;)Landroid/webkit/WebResourceResponse;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Landroid/webkit/WebResourceResponse;"
        }
    .end annotation

    const-string v0, ""

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-boolean v2, p0, Lc/d/b/a/e/a/pr;->y:Z

    invoke-static {p1, v1, v2}, Lb/v/c;->q0(Ljava/lang/String;Landroid/content/Context;Z)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {p0, v1, p2}, Lc/d/b/a/e/a/pr;->e(Ljava/lang/String;Ljava/util/Map;)Landroid/webkit/WebResourceResponse;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    invoke-static {v1}, Lc/d/b/a/e/a/jn2;->t(Landroid/net/Uri;)Lc/d/b/a/e/a/jn2;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 1
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->i:Lc/d/b/a/e/a/fn2;

    .line 2
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/fn2;->b(Lc/d/b/a/e/a/jn2;)Lc/d/b/a/e/a/gn2;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lc/d/b/a/e/a/gn2;->zza()Z

    move-result v2

    if-eqz v2, :cond_1

    new-instance p1, Landroid/webkit/WebResourceResponse;

    invoke-virtual {v1}, Lc/d/b/a/e/a/gn2;->t()Ljava/io/InputStream;

    move-result-object p2

    invoke-direct {p1, v0, v0, p2}, Landroid/webkit/WebResourceResponse;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/io/InputStream;)V

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_0

    :cond_1
    invoke-static {}, Lc/d/b/a/e/a/pm;->d()Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lc/d/b/a/e/a/d4;->b:Lc/d/b/a/e/a/v3;

    invoke-virtual {v0}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0, p1, p2}, Lc/d/b/a/e/a/pr;->e(Ljava/lang/String;Ljava/util/Map;)Landroid/webkit/WebResourceResponse;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :cond_2
    const/4 p1, 0x0

    return-object p1

    .line 3
    :goto_0
    sget-object p2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p2, p2, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 4
    iget-object v0, p2, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iget-object p2, p2, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    invoke-static {v0, p2}, Lc/d/b/a/e/a/ih;->c(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/kh;

    move-result-object p2

    const-string v0, "AdWebViewClient.interceptRequest"

    invoke-interface {p2, p1, v0}, Lc/d/b/a/e/a/kh;->a(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 5
    invoke-static {}, Lc/d/b/a/e/a/pr;->d()Landroid/webkit/WebResourceResponse;

    move-result-object p1

    return-object p1
.end method

.method public final a(Landroid/net/Uri;)V
    .locals 6

    invoke-virtual {p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/pr;->d:Ljava/util/HashMap;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v0, :cond_3

    if-nez v1, :cond_0

    goto/16 :goto_1

    :cond_0
    invoke-virtual {p1}, Landroid/net/Uri;->getEncodedQuery()Ljava/lang/String;

    move-result-object v2

    sget-object v3, Lc/d/b/a/e/a/w2;->i3:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v4, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v5, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_2

    iget-object v3, p0, Lc/d/b/a/e/a/pr;->z:Ljava/util/HashSet;

    invoke-virtual {v3, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    sget-object v3, Lc/d/b/a/e/a/w2;->k3:Lc/d/b/a/e/a/o2;

    .line 3
    iget-object v4, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v4, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-lt v2, v3, :cond_2

    const-string v2, "Parsing gmsg query params on BG thread: "

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_1
    new-instance v3, Ljava/lang/String;

    invoke-direct {v3, v2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    move-object v2, v3

    :goto_0
    invoke-static {v2}, Lb/v/c;->w0(Ljava/lang/String;)V

    .line 5
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 6
    new-instance v3, Lc/d/b/a/a/v/b/z0;

    invoke-direct {v3, p1}, Lc/d/b/a/a/v/b/z0;-><init>(Landroid/net/Uri;)V

    iget-object v2, v2, Lc/d/b/a/a/v/b/g1;->h:Ljava/util/concurrent/Executor;

    .line 7
    new-instance v4, Lc/d/b/a/e/a/pt1;

    invoke-direct {v4, v3}, Lc/d/b/a/e/a/pt1;-><init>(Ljava/util/concurrent/Callable;)V

    invoke-interface {v2, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 8
    new-instance v2, Lc/d/b/a/e/a/nr;

    invoke-direct {v2, p0, v1, v0, p1}, Lc/d/b/a/e/a/nr;-><init>(Lc/d/b/a/e/a/pr;Ljava/util/List;Ljava/lang/String;Landroid/net/Uri;)V

    sget-object p1, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    .line 9
    new-instance v0, Lc/d/b/a/e/a/vs1;

    invoke-direct {v0, v4, v2}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-virtual {v4, v0, p1}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void

    .line 10
    :cond_2
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 11
    invoke-static {p1}, Lc/d/b/a/a/v/b/g1;->m(Landroid/net/Uri;)Ljava/util/Map;

    move-result-object p1

    invoke-virtual {p0, p1, v1, v0}, Lc/d/b/a/e/a/pr;->g(Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)V

    return-void

    :cond_3
    :goto_1
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x20

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "No GMSG handler found for GMSG: "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lb/v/c;->w0(Ljava/lang/String;)V

    sget-object p1, Lc/d/b/a/e/a/w2;->h4:Lc/d/b/a/e/a/o2;

    .line 12
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 13
    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_7

    .line 14
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p1, p1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 15
    invoke-virtual {p1}, Lc/d/b/a/e/a/am;->a()Lc/d/b/a/e/a/z2;

    move-result-object p1

    if-nez p1, :cond_4

    goto :goto_4

    :cond_4
    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result p1

    const/4 v1, 0x2

    if-ge p1, v1, :cond_5

    goto :goto_2

    :cond_5
    const/4 p1, 0x1

    invoke-virtual {v0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_3

    :cond_6
    :goto_2
    const-string p1, "null"

    :goto_3
    sget-object v0, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    new-instance v1, Lc/d/b/a/e/a/lr;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/lr;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    :cond_7
    :goto_4
    return-void
.end method

.method public final b(Lc/d/b/a/e/a/tr2;Lc/d/b/a/e/a/j7;Lc/d/b/a/a/v/a/r;Lc/d/b/a/e/a/l7;Lc/d/b/a/a/v/a/y;ZLc/d/b/a/e/a/i8;Lc/d/b/a/a/v/d;Lc/d/b/a/e/a/fk0;Lc/d/b/a/e/a/yj;Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/el1;Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/mk1;Lc/d/b/a/e/a/g8;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p4

    move-object/from16 v3, p7

    move-object/from16 v4, p9

    move-object/from16 v5, p10

    move-object/from16 v10, p11

    move-object/from16 v11, p12

    move-object/from16 v12, p15

    if-nez p8, :cond_0

    new-instance v6, Lc/d/b/a/a/v/d;

    iget-object v7, v0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v7}, Lc/d/b/a/e/a/ir;->getContext()Landroid/content/Context;

    move-result-object v7

    invoke-direct {v6, v7, v5}, Lc/d/b/a/a/v/d;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/yj;)V

    move-object v13, v6

    goto :goto_0

    :cond_0
    move-object/from16 v13, p8

    :goto_0
    new-instance v6, Lc/d/b/a/e/a/of;

    iget-object v7, v0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-direct {v6, v7, v4}, Lc/d/b/a/e/a/of;-><init>(Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/fk0;)V

    iput-object v6, v0, Lc/d/b/a/e/a/pr;->t:Lc/d/b/a/e/a/of;

    iput-object v5, v0, Lc/d/b/a/e/a/pr;->u:Lc/d/b/a/e/a/yj;

    sget-object v5, Lc/d/b/a/e/a/w2;->x0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v14, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v6, v14, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v6, v5}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-eqz v5, :cond_1

    new-instance v5, Lc/d/b/a/e/a/i7;

    invoke-direct {v5, v1}, Lc/d/b/a/e/a/i7;-><init>(Lc/d/b/a/e/a/j7;)V

    const-string v6, "/adMetadata"

    invoke-virtual {v0, v6, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    :cond_1
    if-eqz v2, :cond_2

    new-instance v5, Lc/d/b/a/e/a/k7;

    invoke-direct {v5, v2}, Lc/d/b/a/e/a/k7;-><init>(Lc/d/b/a/e/a/l7;)V

    const-string v6, "/appEvent"

    invoke-virtual {v0, v6, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    :cond_2
    sget-object v5, Lc/d/b/a/e/a/e8;->k:Lc/d/b/a/e/a/f8;

    const-string v6, "/backButton"

    invoke-virtual {v0, v6, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v5, Lc/d/b/a/e/a/e8;->l:Lc/d/b/a/e/a/f8;

    const-string v6, "/refresh"

    invoke-virtual {v0, v6, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v5, Lc/d/b/a/e/a/e8;->a:Lc/d/b/a/e/a/f8;

    sget-object v5, Lc/d/b/a/e/a/o7;->a:Lc/d/b/a/e/a/f8;

    const-string v6, "/canOpenApp"

    invoke-virtual {v0, v6, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v5, Lc/d/b/a/e/a/n7;->a:Lc/d/b/a/e/a/f8;

    const-string v6, "/canOpenURLs"

    invoke-virtual {v0, v6, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v5, Lc/d/b/a/e/a/p7;->a:Lc/d/b/a/e/a/f8;

    const-string v6, "/canOpenIntents"

    invoke-virtual {v0, v6, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v5, Lc/d/b/a/e/a/e8;->e:Lc/d/b/a/e/a/f8;

    const-string v6, "/close"

    invoke-virtual {v0, v6, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v5, Lc/d/b/a/e/a/e8;->f:Lc/d/b/a/e/a/f8;

    const-string v6, "/customClose"

    invoke-virtual {v0, v6, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v5, Lc/d/b/a/e/a/e8;->o:Lc/d/b/a/e/a/f8;

    const-string v6, "/instrument"

    invoke-virtual {v0, v6, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v5, Lc/d/b/a/e/a/e8;->q:Lc/d/b/a/e/a/f8;

    const-string v6, "/delayPageLoaded"

    invoke-virtual {v0, v6, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v5, Lc/d/b/a/e/a/e8;->r:Lc/d/b/a/e/a/f8;

    const-string v6, "/delayPageClosed"

    invoke-virtual {v0, v6, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v5, Lc/d/b/a/e/a/e8;->s:Lc/d/b/a/e/a/f8;

    const-string v6, "/getLocationInfo"

    invoke-virtual {v0, v6, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v5, Lc/d/b/a/e/a/e8;->h:Lc/d/b/a/e/a/f8;

    const-string v6, "/log"

    invoke-virtual {v0, v6, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    new-instance v5, Lc/d/b/a/e/a/m8;

    iget-object v6, v0, Lc/d/b/a/e/a/pr;->t:Lc/d/b/a/e/a/of;

    invoke-direct {v5, v13, v6, v4}, Lc/d/b/a/e/a/m8;-><init>(Lc/d/b/a/a/v/d;Lc/d/b/a/e/a/of;Lc/d/b/a/e/a/fk0;)V

    const-string v4, "/mraid"

    invoke-virtual {v0, v4, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    iget-object v4, v0, Lc/d/b/a/e/a/pr;->r:Lc/d/b/a/e/a/tf;

    const-string v5, "/mraidLoaded"

    invoke-virtual {v0, v5, v4}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    new-instance v15, Lc/d/b/a/e/a/p8;

    iget-object v6, v0, Lc/d/b/a/e/a/pr;->t:Lc/d/b/a/e/a/of;

    move-object v4, v15

    move-object v5, v13

    move-object/from16 v7, p11

    move-object/from16 v8, p13

    move-object/from16 v9, p14

    invoke-direct/range {v4 .. v9}, Lc/d/b/a/e/a/p8;-><init>(Lc/d/b/a/a/v/d;Lc/d/b/a/e/a/of;Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/mk1;)V

    const-string v4, "/open"

    invoke-virtual {v0, v4, v15}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    new-instance v4, Lc/d/b/a/e/a/rq;

    invoke-direct {v4}, Lc/d/b/a/e/a/rq;-><init>()V

    const-string v5, "/precache"

    invoke-virtual {v0, v5, v4}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v4, Lc/d/b/a/e/a/s7;->a:Lc/d/b/a/e/a/f8;

    const-string v5, "/touch"

    invoke-virtual {v0, v5, v4}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v4, Lc/d/b/a/e/a/e8;->m:Lc/d/b/a/e/a/f8;

    const-string v5, "/video"

    invoke-virtual {v0, v5, v4}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v4, Lc/d/b/a/e/a/e8;->n:Lc/d/b/a/e/a/f8;

    const-string v5, "/videoMeta"

    invoke-virtual {v0, v5, v4}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    const-string v4, "/click"

    if-eqz v10, :cond_3

    if-eqz v11, :cond_3

    .line 3
    new-instance v5, Lc/d/b/a/e/a/sg1;

    invoke-direct {v5, v11, v10}, Lc/d/b/a/e/a/sg1;-><init>(Lc/d/b/a/e/a/el1;Lc/d/b/a/e/a/uu0;)V

    .line 4
    invoke-virtual {v0, v4, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    .line 5
    new-instance v4, Lc/d/b/a/e/a/tg1;

    invoke-direct {v4, v11, v10}, Lc/d/b/a/e/a/tg1;-><init>(Lc/d/b/a/e/a/el1;Lc/d/b/a/e/a/uu0;)V

    goto :goto_1

    .line 6
    :cond_3
    sget-object v5, Lc/d/b/a/e/a/q7;->a:Lc/d/b/a/e/a/f8;

    invoke-virtual {v0, v4, v5}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v4, Lc/d/b/a/e/a/r7;->a:Lc/d/b/a/e/a/f8;

    :goto_1
    const-string v5, "/httpTrack"

    invoke-virtual {v0, v5, v4}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    .line 7
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->x:Lc/d/b/a/e/a/yk;

    .line 8
    iget-object v5, v0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v5}, Lc/d/b/a/e/a/ir;->getContext()Landroid/content/Context;

    move-result-object v5

    invoke-virtual {v4, v5}, Lc/d/b/a/e/a/yk;->f(Landroid/content/Context;)Z

    move-result v4

    if-eqz v4, :cond_4

    new-instance v4, Lc/d/b/a/e/a/l8;

    iget-object v5, v0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v5}, Lc/d/b/a/e/a/ir;->getContext()Landroid/content/Context;

    move-result-object v5

    invoke-direct {v4, v5}, Lc/d/b/a/e/a/l8;-><init>(Landroid/content/Context;)V

    const-string v5, "/logScionEvent"

    invoke-virtual {v0, v5, v4}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    :cond_4
    if-eqz v3, :cond_5

    new-instance v4, Lc/d/b/a/e/a/h8;

    invoke-direct {v4, v3}, Lc/d/b/a/e/a/h8;-><init>(Lc/d/b/a/e/a/i8;)V

    const-string v3, "/setInterstitialProperties"

    invoke-virtual {v0, v3, v4}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    :cond_5
    if-eqz v12, :cond_6

    sget-object v3, Lc/d/b/a/e/a/w2;->g5:Lc/d/b/a/e/a/o2;

    .line 9
    iget-object v4, v14, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 10
    invoke-virtual {v4, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_6

    const-string v3, "/inspectorNetworkExtras"

    invoke-virtual {v0, v3, v12}, Lc/d/b/a/e/a/pr;->v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    :cond_6
    move-object/from16 v3, p1

    iput-object v3, v0, Lc/d/b/a/e/a/pr;->f:Lc/d/b/a/e/a/tr2;

    move-object/from16 v3, p3

    iput-object v3, v0, Lc/d/b/a/e/a/pr;->g:Lc/d/b/a/a/v/a/r;

    iput-object v1, v0, Lc/d/b/a/e/a/pr;->j:Lc/d/b/a/e/a/j7;

    iput-object v2, v0, Lc/d/b/a/e/a/pr;->k:Lc/d/b/a/e/a/l7;

    move-object/from16 v1, p5

    iput-object v1, v0, Lc/d/b/a/e/a/pr;->q:Lc/d/b/a/a/v/a/y;

    iput-object v13, v0, Lc/d/b/a/e/a/pr;->s:Lc/d/b/a/a/v/d;

    move/from16 v1, p6

    iput-boolean v1, v0, Lc/d/b/a/e/a/pr;->l:Z

    return-void
.end method

.method public final c(Landroid/view/View;Lc/d/b/a/e/a/yj;I)V
    .locals 2

    invoke-interface {p2}, Lc/d/b/a/e/a/yj;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    if-lez p3, :cond_0

    invoke-interface {p2, p1}, Lc/d/b/a/e/a/yj;->c(Landroid/view/View;)V

    invoke-interface {p2}, Lc/d/b/a/e/a/yj;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v1, Lc/d/b/a/e/a/jr;

    invoke-direct {v1, p0, p1, p2, p3}, Lc/d/b/a/e/a/jr;-><init>(Lc/d/b/a/e/a/pr;Landroid/view/View;Lc/d/b/a/e/a/yj;I)V

    const-wide/16 p1, 0x64

    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    return-void
.end method

.method public final e(Ljava/lang/String;Ljava/util/Map;)Landroid/webkit/WebResourceResponse;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Landroid/webkit/WebResourceResponse;"
        }
    .end annotation

    new-instance v0, Ljava/net/URL;

    invoke-direct {v0, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    const/16 p1, 0x108

    :try_start_0
    invoke-static {p1}, Landroid/net/TrafficStats;->setThreadStatsTag(I)V

    const/4 p1, 0x0

    :goto_0
    add-int/lit8 p1, p1, 0x1

    const/16 v1, 0x14

    if-gt p1, v1, :cond_9

    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v1

    const/16 v2, 0x2710

    invoke-virtual {v1, v2}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    invoke-virtual {v1, v2}, Ljava/net/URLConnection;->setReadTimeout(I)V

    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v1, v4, v3}, Ljava/net/URLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_0
    instance-of v2, v1, Ljava/net/HttpURLConnection;

    if-eqz v2, :cond_8

    check-cast v1, Ljava/net/HttpURLConnection;

    .line 1
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v3, v2, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    iget-object v4, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v4}, Lc/d/b/a/e/a/ir;->getContext()Landroid/content/Context;

    move-result-object v4

    iget-object v5, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v5}, Lc/d/b/a/e/a/ir;->o()Lc/d/b/a/e/a/tm;

    move-result-object v5

    iget-object v5, v5, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    const/4 v6, 0x0

    const/4 v8, 0x0

    const v9, 0xea60

    move-object v7, v1

    invoke-virtual/range {v3 .. v9}, Lc/d/b/a/a/v/b/g1;->A(Landroid/content/Context;Ljava/lang/String;ZLjava/net/HttpURLConnection;ZI)V

    new-instance v3, Lc/d/b/a/e/a/pm;

    const/4 v4, 0x0

    invoke-direct {v3, v4}, Lc/d/b/a/e/a/pm;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1, v4}, Lc/d/b/a/e/a/pm;->a(Ljava/net/HttpURLConnection;[B)V

    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v5

    invoke-virtual {v3, v1, v5}, Lc/d/b/a/e/a/pm;->b(Ljava/net/HttpURLConnection;I)V

    const/16 v3, 0x12c

    if-lt v5, v3, :cond_7

    const/16 v3, 0x190

    if-ge v5, v3, :cond_7

    const-string v2, "Location"

    invoke-virtual {v1, v2}, Ljava/net/HttpURLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_6

    const-string v3, "tel:"

    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v3, :cond_1

    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    return-object v4

    :cond_1
    :try_start_1
    new-instance v3, Ljava/net/URL;

    invoke-direct {v3, v0, v2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    const-string p1, "Protocol is null"

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    invoke-static {}, Lc/d/b/a/e/a/pr;->d()Landroid/webkit/WebResourceResponse;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    return-object p1

    :cond_2
    :try_start_2
    const-string v4, "http"

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    const-string v4, "https"

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    const-string p1, "Unsupported scheme: "

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result p2

    if-eqz p2, :cond_3

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_2

    :cond_3
    new-instance p2, Ljava/lang/String;

    invoke-direct {p2, p1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    move-object p1, p2

    :goto_2
    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    invoke-static {}, Lc/d/b/a/e/a/pr;->d()Landroid/webkit/WebResourceResponse;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    return-object p1

    :cond_4
    :try_start_3
    const-string v0, "Redirecting to "

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4

    if-eqz v4, :cond_5

    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_3

    :cond_5
    new-instance v2, Ljava/lang/String;

    invoke-direct {v2, v0}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    move-object v0, v2

    :goto_3
    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    move-object v0, v3

    goto/16 :goto_0

    :cond_6
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Missing Location header in redirect"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_7
    iget-object p1, v2, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 4
    invoke-static {v1}, Lc/d/b/a/a/v/b/g1;->n(Ljava/net/HttpURLConnection;)Landroid/webkit/WebResourceResponse;

    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    return-object p1

    :cond_8
    :try_start_4
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Invalid protocol."

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :cond_9
    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    new-instance p1, Ljava/io/IOException;

    const-string p2, "Too many redirects (20)"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :catchall_0
    move-exception p1

    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    throw p1
.end method

.method public final g(Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/f8<",
            "-",
            "Lc/d/b/a/e/a/ir;",
            ">;>;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-static {}, Lb/v/c;->a1()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "Received GMSG: "

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    goto :goto_0

    :cond_0
    new-instance p3, Ljava/lang/String;

    invoke-direct {p3, v0}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {p3}, Lb/v/c;->w0(Ljava/lang/String;)V

    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p3

    invoke-interface {p3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    new-instance v4, Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x4

    add-int/2addr v2, v3

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "  "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ": "

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lb/v/c;->w0(Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lc/d/b/a/e/a/f8;

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {p3, v0, p1}, Lc/d/b/a/e/a/f8;->a(Ljava/lang/Object;Ljava/util/Map;)V

    goto :goto_2

    :cond_2
    return-void
.end method

.method public final i(IIZ)V
    .locals 1

    iget-object p3, p0, Lc/d/b/a/e/a/pr;->r:Lc/d/b/a/e/a/tf;

    invoke-virtual {p3, p1, p2}, Lc/d/b/a/e/a/tf;->f(II)V

    iget-object p3, p0, Lc/d/b/a/e/a/pr;->t:Lc/d/b/a/e/a/of;

    if-eqz p3, :cond_0

    .line 1
    iget-object v0, p3, Lc/d/b/a/e/a/of;->k:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput p1, p3, Lc/d/b/a/e/a/of;->e:I

    iput p2, p3, Lc/d/b/a/e/a/of;->f:I

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_0
    return-void
.end method

.method public final k()Z
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lc/d/b/a/e/a/pr;->n:Z

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final m()Z
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lc/d/b/a/e/a/pr;->o:Z

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final n()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->u:Lc/d/b/a/e/a/yj;

    if-eqz v0, :cond_2

    iget-object v1, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->c0()Landroid/webkit/WebView;

    move-result-object v1

    .line 1
    sget-object v2, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v2

    if-eqz v2, :cond_0

    const/16 v2, 0xa

    .line 2
    invoke-virtual {p0, v1, v0, v2}, Lc/d/b/a/e/a/pr;->c(Landroid/view/View;Lc/d/b/a/e/a/yj;I)V

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/pr;->A:Landroid/view/View$OnAttachStateChangeListener;

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    iget-object v2, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    check-cast v2, Landroid/view/View;

    invoke-virtual {v2, v1}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 4
    :goto_0
    new-instance v1, Lc/d/b/a/e/a/mr;

    invoke-direct {v1, p0, v0}, Lc/d/b/a/e/a/mr;-><init>(Lc/d/b/a/e/a/pr;Lc/d/b/a/e/a/yj;)V

    iput-object v1, p0, Lc/d/b/a/e/a/pr;->A:Landroid/view/View$OnAttachStateChangeListener;

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    check-cast v0, Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    :cond_2
    return-void
.end method

.method public final onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 2

    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const-string v1, "Loading resource: "

    if-eqz v0, :cond_0

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {p1}, Lb/v/c;->w0(Ljava/lang/String;)V

    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object p2

    const-string v0, "gmsg"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-virtual {p1}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object p2

    const-string v0, "mobileads.google.com"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/pr;->a(Landroid/net/Uri;)V

    :cond_1
    return-void
.end method

.method public final onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 0

    iget-object p1, p0, Lc/d/b/a/e/a/pr;->e:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iget-object p2, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {p2}, Lc/d/b/a/e/a/ir;->f0()Z

    move-result p2

    if-eqz p2, :cond_0

    const-string p2, "Blank page loaded, 1..."

    invoke-static {p2}, Lb/v/c;->w0(Ljava/lang/String;)V

    iget-object p2, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {p2}, Lc/d/b/a/e/a/ir;->u0()V

    monitor-exit p1

    return-void

    :cond_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lc/d/b/a/e/a/pr;->v:Z

    iget-object p1, p0, Lc/d/b/a/e/a/pr;->i:Lc/d/b/a/e/a/ts;

    if-eqz p1, :cond_1

    invoke-interface {p1}, Lc/d/b/a/e/a/ts;->a()V

    const/4 p1, 0x0

    iput-object p1, p0, Lc/d/b/a/e/a/pr;->i:Lc/d/b/a/e/a/ts;

    :cond_1
    invoke-virtual {p0}, Lc/d/b/a/e/a/pr;->p()V

    return-void

    :catchall_0
    move-exception p2

    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p2
.end method

.method public final onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lc/d/b/a/e/a/pr;->m:Z

    return-void
.end method

.method public final onRenderProcessGone(Landroid/webkit/WebView;Landroid/webkit/RenderProcessGoneDetail;)Z
    .locals 1
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1a
    .end annotation

    iget-object p1, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-virtual {p2}, Landroid/webkit/RenderProcessGoneDetail;->didCrash()Z

    move-result v0

    invoke-virtual {p2}, Landroid/webkit/RenderProcessGoneDetail;->rendererPriorityAtExit()I

    move-result p2

    invoke-interface {p1, v0, p2}, Lc/d/b/a/e/a/ir;->D0(ZI)Z

    move-result p1

    return p1
.end method

.method public final p()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->h:Lc/d/b/a/e/a/ss;

    if-eqz v0, :cond_4

    iget-boolean v0, p0, Lc/d/b/a/e/a/pr;->v:Z

    if-eqz v0, :cond_0

    iget v0, p0, Lc/d/b/a/e/a/pr;->x:I

    if-lez v0, :cond_1

    :cond_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/pr;->w:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lc/d/b/a/e/a/pr;->m:Z

    if-eqz v0, :cond_4

    :cond_1
    sget-object v0, Lc/d/b/a/e/a/w2;->d1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->l()Lc/d/b/a/e/a/h3;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->l()Lc/d/b/a/e/a/h3;

    move-result-object v0

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/h3;->b:Lc/d/b/a/e/a/j3;

    .line 4
    iget-object v1, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/so;->i()Lc/d/b/a/e/a/g3;

    move-result-object v1

    const-string v2, "awfllc"

    filled-new-array {v2}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lb/v/c;->A0(Lc/d/b/a/e/a/j3;Lc/d/b/a/e/a/g3;[Ljava/lang/String;)Z

    :cond_2
    iget-object v0, p0, Lc/d/b/a/e/a/pr;->h:Lc/d/b/a/e/a/ss;

    iget-boolean v1, p0, Lc/d/b/a/e/a/pr;->w:Z

    const/4 v2, 0x0

    if-nez v1, :cond_3

    iget-boolean v1, p0, Lc/d/b/a/e/a/pr;->m:Z

    if-nez v1, :cond_3

    const/4 v2, 0x1

    :cond_3
    invoke-interface {v0, v2}, Lc/d/b/a/e/a/ss;->a(Z)V

    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/pr;->h:Lc/d/b/a/e/a/ss;

    :cond_4
    iget-object v0, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->E()V

    return-void
.end method

.method public final s(Lc/d/b/a/a/v/a/f;)V
    .locals 9

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->M()Z

    move-result v0

    new-instance v8, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v2, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v2}, Lc/d/b/a/e/a/ir;->q()Lc/d/b/a/e/a/ws;

    move-result-object v2

    invoke-virtual {v2}, Lc/d/b/a/e/a/ws;->d()Z

    move-result v2

    if-nez v2, :cond_0

    move-object v3, v1

    goto :goto_0

    :cond_0
    iget-object v2, p0, Lc/d/b/a/e/a/pr;->f:Lc/d/b/a/e/a/tr2;

    move-object v3, v2

    :goto_0
    if-eqz v0, :cond_1

    move-object v4, v1

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/pr;->g:Lc/d/b/a/a/v/a/r;

    move-object v4, v0

    :goto_1
    iget-object v5, p0, Lc/d/b/a/e/a/pr;->q:Lc/d/b/a/a/v/a/y;

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->o()Lc/d/b/a/e/a/tm;

    move-result-object v6

    iget-object v7, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    move-object v1, v8

    move-object v2, p1

    invoke-direct/range {v1 .. v7}, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;-><init>(Lc/d/b/a/a/v/a/f;Lc/d/b/a/e/a/tr2;Lc/d/b/a/a/v/a/r;Lc/d/b/a/a/v/a/y;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/ir;)V

    invoke-virtual {p0, v8}, Lc/d/b/a/e/a/pr;->t(Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;)V

    return-void
.end method

.method public shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;
    .locals 0

    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, Lc/d/b/a/e/a/pr;->A(Ljava/lang/String;Ljava/util/Map;)Landroid/webkit/WebResourceResponse;

    move-result-object p1

    return-object p1
.end method

.method public final shouldOverrideKeyEvent(Landroid/webkit/WebView;Landroid/view/KeyEvent;)Z
    .locals 0

    invoke-virtual {p2}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result p1

    const/16 p2, 0x4f

    if-eq p1, p2, :cond_0

    const/16 p2, 0xde

    if-eq p1, p2, :cond_0

    packed-switch p1, :pswitch_data_0

    packed-switch p1, :pswitch_data_1

    const/4 p1, 0x0

    return p1

    :cond_0
    :pswitch_0
    const/4 p1, 0x1

    return p1

    :pswitch_data_0
    .packed-switch 0x55
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x7e
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z
    .locals 9

    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const-string v2, "AdWebView shouldOverrideUrlLoading: "

    if-eqz v1, :cond_0

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {v0}, Lb/v/c;->w0(Ljava/lang/String;)V

    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v1

    const-string v2, "gmsg"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object v1

    const-string v2, "mobileads.google.com"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/pr;->a(Landroid/net/Uri;)V

    goto/16 :goto_5

    :cond_1
    iget-boolean v1, p0, Lc/d/b/a/e/a/pr;->l:Z

    if-eqz v1, :cond_5

    iget-object v1, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->c0()Landroid/webkit/WebView;

    move-result-object v1

    if-ne p1, v1, :cond_5

    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v1

    const-string v2, "http"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    const-string v2, "https"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_5

    :cond_2
    iget-object v0, p0, Lc/d/b/a/e/a/pr;->f:Lc/d/b/a/e/a/tr2;

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lc/d/b/a/e/a/tr2;->z()V

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->u:Lc/d/b/a/e/a/yj;

    if-eqz v0, :cond_3

    invoke-interface {v0, p2}, Lc/d/b/a/e/a/yj;->t(Ljava/lang/String;)V

    :cond_3
    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/pr;->f:Lc/d/b/a/e/a/tr2;

    :cond_4
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_5
    iget-object p1, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->c0()Landroid/webkit/WebView;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->willNotDraw()Z

    move-result p1

    if-nez p1, :cond_a

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->D()Lc/d/b/a/e/a/ga2;

    move-result-object p1

    if-eqz p1, :cond_7

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/ga2;->a(Landroid/net/Uri;)Z

    move-result v1

    if-eqz v1, :cond_7

    iget-object v1, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v2}, Lc/d/b/a/e/a/ir;->h()Landroid/app/Activity;

    move-result-object v3

    check-cast v2, Landroid/view/View;

    invoke-virtual {p1, v0, v1, v2, v3}, Lc/d/b/a/e/a/ga2;->b(Landroid/net/Uri;Landroid/content/Context;Landroid/view/View;Landroid/app/Activity;)Landroid/net/Uri;

    move-result-object v0
    :try_end_0
    .catch Lc/d/b/a/e/a/ha2; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "Unable to append parameter to URL: "

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-eqz v2, :cond_6

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_6
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_1
    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    :cond_7
    :goto_2
    iget-object p1, p0, Lc/d/b/a/e/a/pr;->s:Lc/d/b/a/a/v/d;

    if-eqz p1, :cond_9

    invoke-virtual {p1}, Lc/d/b/a/a/v/d;->a()Z

    move-result p1

    if-eqz p1, :cond_8

    goto :goto_3

    :cond_8
    iget-object p1, p0, Lc/d/b/a/e/a/pr;->s:Lc/d/b/a/a/v/d;

    invoke-virtual {p1, p2}, Lc/d/b/a/a/v/d;->b(Ljava/lang/String;)V

    goto :goto_5

    :cond_9
    :goto_3
    new-instance p1, Lc/d/b/a/a/v/a/f;

    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-string v1, "android.intent.action.VIEW"

    move-object v0, p1

    invoke-direct/range {v0 .. v8}, Lc/d/b/a/a/v/a/f;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/a/v/a/w;)V

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/pr;->s(Lc/d/b/a/a/v/a/f;)V

    goto :goto_5

    :cond_a
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "AdWebView unable to handle URL: "

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_b

    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_4

    :cond_b
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, p2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_4
    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    :goto_5
    const/4 p1, 0x1

    return p1
.end method

.method public final t(Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->t:Lc/d/b/a/e/a/of;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    .line 1
    iget-object v3, v0, Lc/d/b/a/e/a/of;->k:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/of;->r:Landroid/widget/PopupWindow;

    if-eqz v0, :cond_0

    move v2, v1

    :cond_0
    monitor-exit v3

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    .line 2
    :cond_1
    :goto_0
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->b:Lc/d/b/a/a/v/a/p;

    .line 3
    iget-object v0, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->getContext()Landroid/content/Context;

    move-result-object v0

    xor-int/2addr v1, v2

    invoke-static {v0, p1, v1}, Lc/d/b/a/a/v/a/p;->a(Landroid/content/Context;Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;Z)V

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->u:Lc/d/b/a/e/a/yj;

    if-eqz v0, :cond_3

    iget-object v1, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->m:Ljava/lang/String;

    if-nez v1, :cond_2

    iget-object p1, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->b:Lc/d/b/a/a/v/a/f;

    if-eqz p1, :cond_2

    iget-object v1, p1, Lc/d/b/a/a/v/a/f;->c:Ljava/lang/String;

    :cond_2
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/yj;->t(Ljava/lang/String;)V

    :cond_3
    return-void
.end method

.method public final v(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/f8<",
            "-",
            "Lc/d/b/a/e/a/ir;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/pr;->d:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-nez v1, :cond_0

    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iget-object v2, p0, Lc/d/b/a/e/a/pr;->d:Ljava/util/HashMap;

    invoke-virtual {v2, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    invoke-interface {v1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final y()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->u:Lc/d/b/a/e/a/yj;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lc/d/b/a/e/a/yj;->d()V

    iput-object v1, p0, Lc/d/b/a/e/a/pr;->u:Lc/d/b/a/e/a/yj;

    .line 1
    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/pr;->A:Landroid/view/View$OnAttachStateChangeListener;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v2, p0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    check-cast v2, Landroid/view/View;

    invoke-virtual {v2, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 2
    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/pr;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v2, p0, Lc/d/b/a/e/a/pr;->d:Ljava/util/HashMap;

    invoke-virtual {v2}, Ljava/util/HashMap;->clear()V

    iput-object v1, p0, Lc/d/b/a/e/a/pr;->f:Lc/d/b/a/e/a/tr2;

    iput-object v1, p0, Lc/d/b/a/e/a/pr;->g:Lc/d/b/a/a/v/a/r;

    iput-object v1, p0, Lc/d/b/a/e/a/pr;->h:Lc/d/b/a/e/a/ss;

    iput-object v1, p0, Lc/d/b/a/e/a/pr;->i:Lc/d/b/a/e/a/ts;

    iput-object v1, p0, Lc/d/b/a/e/a/pr;->j:Lc/d/b/a/e/a/j7;

    iput-object v1, p0, Lc/d/b/a/e/a/pr;->k:Lc/d/b/a/e/a/l7;

    const/4 v2, 0x0

    iput-boolean v2, p0, Lc/d/b/a/e/a/pr;->l:Z

    iput-boolean v2, p0, Lc/d/b/a/e/a/pr;->n:Z

    iput-boolean v2, p0, Lc/d/b/a/e/a/pr;->o:Z

    iput-object v1, p0, Lc/d/b/a/e/a/pr;->q:Lc/d/b/a/a/v/a/y;

    iput-object v1, p0, Lc/d/b/a/e/a/pr;->s:Lc/d/b/a/a/v/d;

    iget-object v2, p0, Lc/d/b/a/e/a/pr;->t:Lc/d/b/a/e/a/of;

    if-eqz v2, :cond_2

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Lc/d/b/a/e/a/of;->f(Z)V

    iput-object v1, p0, Lc/d/b/a/e/a/pr;->t:Lc/d/b/a/e/a/of;

    :cond_2
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final z()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->f:Lc/d/b/a/e/a/tr2;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lc/d/b/a/e/a/tr2;->z()V

    :cond_0
    return-void
.end method
