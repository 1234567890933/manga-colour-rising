.class public final Lc/d/e/a0/z/m;
.super Lc/d/e/x;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/d/e/a0/z/m$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/e/x<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/e/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/e/u<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lc/d/e/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/e/m<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:Lc/d/e/i;

.field public final d:Lc/d/e/b0/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/e/b0/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final e:Lc/d/e/a0/z/m$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/e/a0/z/m<",
            "TT;>.b;"
        }
    .end annotation
.end field

.field public f:Lc/d/e/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/e/x<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/e/u;Lc/d/e/m;Lc/d/e/i;Lc/d/e/b0/a;Lc/d/e/y;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/e/u<",
            "TT;>;",
            "Lc/d/e/m<",
            "TT;>;",
            "Lc/d/e/i;",
            "Lc/d/e/b0/a<",
            "TT;>;",
            "Lc/d/e/y;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/e/x;-><init>()V

    new-instance p5, Lc/d/e/a0/z/m$b;

    const/4 v0, 0x0

    invoke-direct {p5, p0, v0}, Lc/d/e/a0/z/m$b;-><init>(Lc/d/e/a0/z/m;Lc/d/e/a0/z/m$a;)V

    iput-object p5, p0, Lc/d/e/a0/z/m;->e:Lc/d/e/a0/z/m$b;

    iput-object p1, p0, Lc/d/e/a0/z/m;->a:Lc/d/e/u;

    iput-object p2, p0, Lc/d/e/a0/z/m;->b:Lc/d/e/m;

    iput-object p3, p0, Lc/d/e/a0/z/m;->c:Lc/d/e/i;

    iput-object p4, p0, Lc/d/e/a0/z/m;->d:Lc/d/e/b0/a;

    return-void
.end method


# virtual methods
.method public a(Lc/d/e/c0/a;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/e/c0/a;",
            ")TT;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/e/a0/z/m;->b:Lc/d/e/m;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    .line 1
    iget-object v0, p0, Lc/d/e/a0/z/m;->f:Lc/d/e/x;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/d/e/a0/z/m;->c:Lc/d/e/i;

    iget-object v2, p0, Lc/d/e/a0/z/m;->d:Lc/d/e/b0/a;

    invoke-virtual {v0, v1, v2}, Lc/d/e/i;->d(Lc/d/e/y;Lc/d/e/b0/a;)Lc/d/e/x;

    move-result-object v0

    iput-object v0, p0, Lc/d/e/a0/z/m;->f:Lc/d/e/x;

    .line 2
    :goto_0
    invoke-virtual {v0, p1}, Lc/d/e/x;->a(Lc/d/e/c0/a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 3
    :cond_1
    :try_start_0
    invoke-virtual {p1}, Lc/d/e/c0/a;->x()Lc/d/e/c0/b;
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Lc/d/e/c0/d; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_1

    const/4 v0, 0x0

    :try_start_1
    sget-object v2, Lc/d/e/a0/z/o;->X:Lc/d/e/x;

    invoke-virtual {v2, p1}, Lc/d/e/x;->a(Lc/d/e/c0/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/e/n;
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Lc/d/e/c0/d; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    new-instance v0, Lc/d/e/v;

    invoke-direct {v0, p1}, Lc/d/e/v;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :catch_2
    move-exception p1

    new-instance v0, Lc/d/e/o;

    invoke-direct {v0, p1}, Lc/d/e/o;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :catch_3
    move-exception p1

    new-instance v0, Lc/d/e/v;

    invoke-direct {v0, p1}, Lc/d/e/v;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :catch_4
    move-exception p1

    const/4 v0, 0x1

    :goto_1
    if-eqz v0, :cond_3

    sget-object p1, Lc/d/e/p;->a:Lc/d/e/p;

    .line 4
    :goto_2
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    instance-of v0, p1, Lc/d/e/p;

    if-eqz v0, :cond_2

    return-object v1

    .line 5
    :cond_2
    iget-object v0, p0, Lc/d/e/a0/z/m;->b:Lc/d/e/m;

    iget-object v1, p0, Lc/d/e/a0/z/m;->d:Lc/d/e/b0/a;

    .line 6
    iget-object v1, v1, Lc/d/e/b0/a;->b:Ljava/lang/reflect/Type;

    .line 7
    iget-object v2, p0, Lc/d/e/a0/z/m;->e:Lc/d/e/a0/z/m$b;

    invoke-interface {v0, p1, v1, v2}, Lc/d/e/m;->a(Lc/d/e/n;Ljava/lang/reflect/Type;Lc/d/e/l;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 8
    :cond_3
    new-instance v0, Lc/d/e/v;

    invoke-direct {v0, p1}, Lc/d/e/v;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public b(Lc/d/e/c0/c;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/e/c0/c;",
            "TT;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/e/a0/z/m;->a:Lc/d/e/u;

    if-nez v0, :cond_1

    .line 1
    iget-object v0, p0, Lc/d/e/a0/z/m;->f:Lc/d/e/x;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/d/e/a0/z/m;->c:Lc/d/e/i;

    const/4 v1, 0x0

    iget-object v2, p0, Lc/d/e/a0/z/m;->d:Lc/d/e/b0/a;

    invoke-virtual {v0, v1, v2}, Lc/d/e/i;->d(Lc/d/e/y;Lc/d/e/b0/a;)Lc/d/e/x;

    move-result-object v0

    iput-object v0, p0, Lc/d/e/a0/z/m;->f:Lc/d/e/x;

    .line 2
    :goto_0
    invoke-virtual {v0, p1, p2}, Lc/d/e/x;->b(Lc/d/e/c0/c;Ljava/lang/Object;)V

    return-void

    :cond_1
    if-nez p2, :cond_2

    invoke-virtual {p1}, Lc/d/e/c0/c;->k()Lc/d/e/c0/c;

    return-void

    :cond_2
    iget-object v1, p0, Lc/d/e/a0/z/m;->d:Lc/d/e/b0/a;

    .line 3
    iget-object v1, v1, Lc/d/e/b0/a;->b:Ljava/lang/reflect/Type;

    .line 4
    iget-object v2, p0, Lc/d/e/a0/z/m;->e:Lc/d/e/a0/z/m$b;

    invoke-interface {v0, p2, v1, v2}, Lc/d/e/u;->a(Ljava/lang/Object;Ljava/lang/reflect/Type;Lc/d/e/t;)Lc/d/e/n;

    move-result-object p2

    .line 5
    sget-object v0, Lc/d/e/a0/z/o;->X:Lc/d/e/x;

    invoke-virtual {v0, p1, p2}, Lc/d/e/x;->b(Lc/d/e/c0/c;Ljava/lang/Object;)V

    return-void
.end method
