.class public Lb/a0/y/q/e/f;
.super Lb/a0/y/q/e/c;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lb/a0/y/q/e/c<",
        "Lb/a0/y/q/b;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "NetworkNotRoamingCtrlr"

    invoke-static {v0}, Lb/a0/m;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb/a0/y/q/e/f;->e:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lb/a0/y/t/t/a;)V
    .locals 0

    invoke-static {p1, p2}, Lb/a0/y/q/f/g;->a(Landroid/content/Context;Lb/a0/y/t/t/a;)Lb/a0/y/q/f/g;

    move-result-object p1

    .line 1
    iget-object p1, p1, Lb/a0/y/q/f/g;->c:Lb/a0/y/q/f/e;

    .line 2
    invoke-direct {p0, p1}, Lb/a0/y/q/e/c;-><init>(Lb/a0/y/q/f/d;)V

    return-void
.end method


# virtual methods
.method public b(Lb/a0/y/s/p;)Z
    .locals 1

    iget-object p1, p1, Lb/a0/y/s/p;->j:Lb/a0/d;

    .line 1
    iget-object p1, p1, Lb/a0/d;->a:Lb/a0/n;

    .line 2
    sget-object v0, Lb/a0/n;->e:Lb/a0/n;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public c(Ljava/lang/Object;)Z
    .locals 5

    check-cast p1, Lb/a0/y/q/b;

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/16 v3, 0x18

    if-ge v0, v3, :cond_0

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v3, Lb/a0/y/q/e/f;->e:Ljava/lang/String;

    new-array v2, v2, [Ljava/lang/Throwable;

    const-string v4, "Not-roaming network constraint is not supported before API 24, only checking for connected state."

    invoke-virtual {v0, v3, v4, v2}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    .line 2
    iget-boolean p1, p1, Lb/a0/y/q/b;->a:Z

    xor-int/2addr p1, v1

    goto :goto_1

    :cond_0
    iget-boolean v0, p1, Lb/a0/y/q/b;->a:Z

    if-eqz v0, :cond_2

    .line 3
    iget-boolean p1, p1, Lb/a0/y/q/b;->d:Z

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    move v1, v2

    :cond_2
    :goto_0
    move p1, v1

    :goto_1
    return p1
.end method
