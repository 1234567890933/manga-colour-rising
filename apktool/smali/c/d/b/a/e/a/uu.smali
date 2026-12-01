.class public final Lc/d/b/a/e/a/uu;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/co0;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/x8;

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/co0;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/x8;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/yn0;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ao0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lc/d/b/a/e/a/hv;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hv;Landroid/content/Context;Lc/d/b/a/e/a/x8;)V
    .locals 1

    iput-object p1, p0, Lc/d/b/a/e/a/uu;->g:Lc/d/b/a/e/a/hv;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/uu;->a:Landroid/content/Context;

    iput-object p3, p0, Lc/d/b/a/e/a/uu;->b:Lc/d/b/a/e/a/x8;

    .line 1
    new-instance p1, Lc/d/b/a/e/a/r92;

    invoke-direct {p1, p0}, Lc/d/b/a/e/a/r92;-><init>(Ljava/lang/Object;)V

    .line 2
    iput-object p1, p0, Lc/d/b/a/e/a/uu;->c:Lc/d/b/a/e/a/w92;

    .line 3
    new-instance p2, Lc/d/b/a/e/a/r92;

    const-string v0, "instance cannot be null"

    .line 4
    invoke-static {p3, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    invoke-direct {p2, p3}, Lc/d/b/a/e/a/r92;-><init>(Ljava/lang/Object;)V

    .line 6
    iput-object p2, p0, Lc/d/b/a/e/a/uu;->d:Lc/d/b/a/e/a/w92;

    new-instance p3, Lc/d/b/a/e/a/zn0;

    invoke-direct {p3, p2}, Lc/d/b/a/e/a/zn0;-><init>(Lc/d/b/a/e/a/w92;)V

    iput-object p3, p0, Lc/d/b/a/e/a/uu;->e:Lc/d/b/a/e/a/w92;

    new-instance p2, Lc/d/b/a/e/a/bo0;

    invoke-direct {p2, p1, p3}, Lc/d/b/a/e/a/bo0;-><init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V

    .line 7
    sget-object p1, Lc/d/b/a/e/a/p92;->c:Ljava/lang/Object;

    instance-of p1, p2, Lc/d/b/a/e/a/p92;

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Lc/d/b/a/e/a/p92;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/p92;-><init>(Lc/d/b/a/e/a/w92;)V

    move-object p2, p1

    .line 8
    :goto_0
    iput-object p2, p0, Lc/d/b/a/e/a/uu;->f:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Lc/d/b/a/e/a/su;
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/su;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/su;-><init>(Lc/d/b/a/e/a/uu;)V

    return-object v0
.end method
