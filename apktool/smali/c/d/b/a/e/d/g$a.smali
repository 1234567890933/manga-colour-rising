.class public abstract Lc/d/b/a/e/d/g$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/b/a/e/d/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "a"
.end annotation


# instance fields
.field public final b:J

.field public final c:J

.field public final d:Z

.field public final synthetic e:Lc/d/b/a/e/d/g;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/g;Z)V
    .locals 2

    iput-object p1, p0, Lc/d/b/a/e/d/g$a;->e:Lc/d/b/a/e/d/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, Lc/d/b/a/e/d/g;->b:Lc/d/b/a/b/k/b;

    invoke-interface {v0}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v0

    iput-wide v0, p0, Lc/d/b/a/e/d/g$a;->b:J

    iget-object p1, p1, Lc/d/b/a/e/d/g;->b:Lc/d/b/a/b/k/b;

    invoke-interface {p1}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v0

    iput-wide v0, p0, Lc/d/b/a/e/d/g$a;->c:J

    iput-boolean p2, p0, Lc/d/b/a/e/d/g$a;->d:Z

    return-void
.end method


# virtual methods
.method public abstract a()V
.end method

.method public b()V
    .locals 0

    return-void
.end method

.method public run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/d/g$a;->e:Lc/d/b/a/e/d/g;

    .line 1
    iget-boolean v0, v0, Lc/d/b/a/e/d/g;->f:Z

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lc/d/b/a/e/d/g$a;->b()V

    return-void

    :cond_0
    :try_start_0
    invoke-virtual {p0}, Lc/d/b/a/e/d/g$a;->a()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    iget-object v1, p0, Lc/d/b/a/e/d/g$a;->e:Lc/d/b/a/e/d/g;

    const/4 v2, 0x0

    iget-boolean v3, p0, Lc/d/b/a/e/d/g$a;->d:Z

    .line 3
    invoke-virtual {v1, v0, v2, v3}, Lc/d/b/a/e/d/g;->d(Ljava/lang/Exception;ZZ)V

    .line 4
    invoke-virtual {p0}, Lc/d/b/a/e/d/g$a;->b()V

    return-void
.end method
