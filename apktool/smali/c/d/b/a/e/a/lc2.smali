.class public abstract Lc/d/b/a/e/a/lc2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/eb2;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Lc/d/b/a/e/a/xl0;

.field public e:Ljava/lang/reflect/Method;

.field public final f:I

.field public final g:I


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eb2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xl0;II)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    iput-object p1, p0, Lc/d/b/a/e/a/lc2;->a:Lc/d/b/a/e/a/eb2;

    iput-object p2, p0, Lc/d/b/a/e/a/lc2;->b:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/lc2;->c:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    iput p5, p0, Lc/d/b/a/e/a/lc2;->f:I

    iput p6, p0, Lc/d/b/a/e/a/lc2;->g:I

    return-void
.end method


# virtual methods
.method public abstract a()V
.end method

.method public b()Ljava/lang/Void;
    .locals 11

    const/4 v0, 0x0

    :try_start_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v1

    iget-object v3, p0, Lc/d/b/a/e/a/lc2;->a:Lc/d/b/a/e/a/eb2;

    iget-object v4, p0, Lc/d/b/a/e/a/lc2;->b:Ljava/lang/String;

    iget-object v5, p0, Lc/d/b/a/e/a/lc2;->c:Ljava/lang/String;

    invoke-virtual {v3, v4, v5}, Lc/d/b/a/e/a/eb2;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v3

    iput-object v3, p0, Lc/d/b/a/e/a/lc2;->e:Ljava/lang/reflect/Method;

    if-nez v3, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/lc2;->a()V

    iget-object v3, p0, Lc/d/b/a/e/a/lc2;->a:Lc/d/b/a/e/a/eb2;

    .line 1
    iget-object v4, v3, Lc/d/b/a/e/a/eb2;->l:Lc/d/b/a/e/a/d72;

    if-eqz v4, :cond_1

    .line 2
    iget v6, p0, Lc/d/b/a/e/a/lc2;->f:I

    const/high16 v3, -0x80000000

    if-eq v6, v3, :cond_1

    iget v5, p0, Lc/d/b/a/e/a/lc2;->g:I

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v7

    sub-long/2addr v7, v1

    const-wide/16 v1, 0x3e8

    div-long/2addr v7, v1

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-virtual/range {v4 .. v10}, Lc/d/b/a/e/a/d72;->a(IIJLjava/lang/String;Ljava/lang/Exception;)V
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/lc2;->b()Ljava/lang/Void;

    const/4 v0, 0x0

    return-object v0
.end method
