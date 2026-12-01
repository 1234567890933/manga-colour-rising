.class public final Lc/d/b/a/e/a/x1;
.super Lc/d/b/a/e/a/u0;
.source ""


# instance fields
.field public final b:Lc/d/b/a/a/n;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/n;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/u0;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/x1;->b:Lc/d/b/a/a/n;

    return-void
.end method


# virtual methods
.method public final i1(Lc/d/b/a/e/a/js2;)V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/x1;->b:Lc/d/b/a/a/n;

    if-eqz v0, :cond_0

    iget v1, p1, Lc/d/b/a/e/a/js2;->c:I

    iget-object v2, p1, Lc/d/b/a/e/a/js2;->d:Ljava/lang/String;

    iget-wide v3, p1, Lc/d/b/a/e/a/js2;->e:J

    .line 1
    new-instance p1, Lc/d/b/a/a/g;

    invoke-direct {p1, v1, v2, v3, v4}, Lc/d/b/a/a/g;-><init>(ILjava/lang/String;J)V

    .line 2
    invoke-interface {v0, p1}, Lc/d/b/a/a/n;->a(Lc/d/b/a/a/g;)V

    :cond_0
    return-void
.end method
