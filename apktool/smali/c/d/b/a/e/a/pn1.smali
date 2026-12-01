.class public final Lc/d/b/a/e/a/pn1;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static volatile d:Lc/d/b/a/e/a/w80;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:Lc/d/b/a/g/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/g/f<",
            "Lc/d/b/a/e/a/co2;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/w80;->c:Lc/d/b/a/e/a/w80;

    sput-object v0, Lc/d/b/a/e/a/pn1;->d:Lc/d/b/a/e/a/w80;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lc/d/b/a/g/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/concurrent/Executor;",
            "Lc/d/b/a/g/f<",
            "Lc/d/b/a/e/a/co2;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/pn1;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/pn1;->b:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Lc/d/b/a/e/a/pn1;->c:Lc/d/b/a/g/f;

    return-void
.end method

.method public static a(Landroid/content/Context;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/pn1;
    .locals 3

    new-instance v0, Lc/d/b/a/e/a/nn1;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/nn1;-><init>(Landroid/content/Context;)V

    const-string v1, "Executor must not be null"

    .line 1
    invoke-static {p1, v1}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "Callback must not be null"

    invoke-static {v0, v1}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lc/d/b/a/g/t;

    invoke-direct {v1}, Lc/d/b/a/g/t;-><init>()V

    new-instance v2, Lc/d/b/a/g/v;

    invoke-direct {v2, v1, v0}, Lc/d/b/a/g/v;-><init>(Lc/d/b/a/g/t;Ljava/util/concurrent/Callable;)V

    invoke-interface {p1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 2
    new-instance v0, Lc/d/b/a/e/a/pn1;

    invoke-direct {v0, p0, p1, v1}, Lc/d/b/a/e/a/pn1;-><init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lc/d/b/a/g/f;)V

    return-object v0
.end method


# virtual methods
.method public final b(IJ)Lc/d/b/a/g/f;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ)",
            "Lc/d/b/a/g/f<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move v1, p1

    move-wide v2, p2

    invoke-virtual/range {v0 .. v7}, Lc/d/b/a/e/a/pn1;->f(IJLjava/lang/Exception;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Lc/d/b/a/g/f;

    move-result-object p1

    return-object p1
.end method

.method public final c(IJLjava/lang/Exception;)Lc/d/b/a/g/f;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Ljava/lang/Exception;",
            ")",
            "Lc/d/b/a/g/f<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move v1, p1

    move-wide v2, p2

    move-object v4, p4

    invoke-virtual/range {v0 .. v7}, Lc/d/b/a/e/a/pn1;->f(IJLjava/lang/Exception;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Lc/d/b/a/g/f;

    move-result-object p1

    return-object p1
.end method

.method public final d(IJLjava/lang/String;)Lc/d/b/a/g/f;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lc/d/b/a/g/f<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move v1, p1

    move-wide v2, p2

    move-object v5, p4

    invoke-virtual/range {v0 .. v7}, Lc/d/b/a/e/a/pn1;->f(IJLjava/lang/Exception;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Lc/d/b/a/g/f;

    move-result-object p1

    return-object p1
.end method

.method public final e(ILjava/lang/String;)Lc/d/b/a/g/f;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            ")",
            "Lc/d/b/a/g/f<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    const-wide/16 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move v1, p1

    move-object v7, p2

    invoke-virtual/range {v0 .. v7}, Lc/d/b/a/e/a/pn1;->f(IJLjava/lang/Exception;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Lc/d/b/a/g/f;

    move-result-object p1

    return-object p1
.end method

.method public final f(IJLjava/lang/Exception;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Lc/d/b/a/g/f;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Ljava/lang/Exception;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lc/d/b/a/g/f<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lc/d/b/a/e/a/y90;->v()Lc/d/b/a/e/a/v40;

    move-result-object p6

    iget-object v0, p0, Lc/d/b/a/e/a/pn1;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    .line 1
    iget-boolean v1, p6, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {p6}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, p6, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v1, p6, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/y90;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/y90;->x(Lc/d/b/a/e/a/y90;Ljava/lang/String;)V

    .line 2
    iget-boolean v0, p6, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v0, :cond_1

    invoke-virtual {p6}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, p6, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v0, p6, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/y90;

    invoke-static {v0, p2, p3}, Lc/d/b/a/e/a/y90;->y(Lc/d/b/a/e/a/y90;J)V

    .line 3
    sget-object p2, Lc/d/b/a/e/a/pn1;->d:Lc/d/b/a/e/a/w80;

    .line 4
    iget-boolean p3, p6, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p3, :cond_2

    invoke-virtual {p6}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, p6, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object p3, p6, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p3, Lc/d/b/a/e/a/y90;

    invoke-static {p3, p2}, Lc/d/b/a/e/a/y90;->D(Lc/d/b/a/e/a/y90;Lc/d/b/a/e/a/w80;)V

    if-eqz p4, :cond_5

    .line 5
    sget-object p2, Lc/d/b/a/e/a/eq1;->a:Ljava/lang/Object;

    new-instance p2, Ljava/io/StringWriter;

    invoke-direct {p2}, Ljava/io/StringWriter;-><init>()V

    new-instance p3, Ljava/io/PrintWriter;

    invoke-direct {p3, p2}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 6
    sget-object v0, Lc/d/b/a/e/a/e32;->a:Lc/d/b/a/e/a/y22;

    invoke-virtual {v0, p4, p3}, Lc/d/b/a/e/a/y22;->c(Ljava/lang/Throwable;Ljava/io/PrintWriter;)V

    .line 7
    invoke-virtual {p2}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object p2

    .line 8
    iget-boolean p3, p6, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p3, :cond_3

    invoke-virtual {p6}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, p6, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3
    iget-object p3, p6, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p3, Lc/d/b/a/e/a/y90;

    invoke-static {p3, p2}, Lc/d/b/a/e/a/y90;->z(Lc/d/b/a/e/a/y90;Ljava/lang/String;)V

    .line 9
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p2

    .line 10
    iget-boolean p3, p6, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p3, :cond_4

    invoke-virtual {p6}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, p6, Lc/d/b/a/e/a/u42;->d:Z

    :cond_4
    iget-object p3, p6, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p3, Lc/d/b/a/e/a/y90;

    invoke-static {p3, p2}, Lc/d/b/a/e/a/y90;->A(Lc/d/b/a/e/a/y90;Ljava/lang/String;)V

    :cond_5
    if-eqz p7, :cond_7

    .line 11
    iget-boolean p2, p6, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p2, :cond_6

    invoke-virtual {p6}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, p6, Lc/d/b/a/e/a/u42;->d:Z

    :cond_6
    iget-object p2, p6, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p2, Lc/d/b/a/e/a/y90;

    invoke-static {p2, p7}, Lc/d/b/a/e/a/y90;->B(Lc/d/b/a/e/a/y90;Ljava/lang/String;)V

    :cond_7
    if-eqz p5, :cond_9

    .line 12
    iget-boolean p2, p6, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p2, :cond_8

    invoke-virtual {p6}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, p6, Lc/d/b/a/e/a/u42;->d:Z

    :cond_8
    iget-object p2, p6, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p2, Lc/d/b/a/e/a/y90;

    invoke-static {p2, p5}, Lc/d/b/a/e/a/y90;->C(Lc/d/b/a/e/a/y90;Ljava/lang/String;)V

    .line 13
    :cond_9
    iget-object p2, p0, Lc/d/b/a/e/a/pn1;->c:Lc/d/b/a/g/f;

    iget-object p3, p0, Lc/d/b/a/e/a/pn1;->b:Ljava/util/concurrent/Executor;

    new-instance p4, Lc/d/b/a/e/a/on1;

    invoke-direct {p4, p6, p1}, Lc/d/b/a/e/a/on1;-><init>(Lc/d/b/a/e/a/v40;I)V

    check-cast p2, Lc/d/b/a/g/t;

    .line 14
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p1, Lc/d/b/a/g/t;

    invoke-direct {p1}, Lc/d/b/a/g/t;-><init>()V

    iget-object p5, p2, Lc/d/b/a/g/t;->b:Lc/d/b/a/g/q;

    new-instance p6, Lc/d/b/a/g/i;

    .line 15
    sget p7, Lc/d/b/a/g/u;->a:I

    .line 16
    invoke-direct {p6, p3, p4, p1}, Lc/d/b/a/g/i;-><init>(Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/on1;Lc/d/b/a/g/t;)V

    invoke-virtual {p5, p6}, Lc/d/b/a/g/q;->b(Lc/d/b/a/g/r;)V

    invoke-virtual {p2}, Lc/d/b/a/g/t;->g()V

    return-object p1
.end method
