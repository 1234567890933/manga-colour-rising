.class public final synthetic Lc/d/b/a/e/a/hp;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/ip;

.field public final c:Z

.field public final d:J


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ip;ZJ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/hp;->b:Lc/d/b/a/e/a/ip;

    iput-boolean p2, p0, Lc/d/b/a/e/a/hp;->c:Z

    iput-wide p3, p0, Lc/d/b/a/e/a/hp;->d:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/hp;->b:Lc/d/b/a/e/a/ip;

    iget-boolean v1, p0, Lc/d/b/a/e/a/hp;->c:Z

    iget-wide v2, p0, Lc/d/b/a/e/a/hp;->d:J

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/ip;->d:Lc/d/b/a/e/a/so;

    invoke-interface {v0, v1, v2, v3}, Lc/d/b/a/e/a/so;->K0(ZJ)V

    return-void
.end method
