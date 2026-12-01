.class public Lb/a0/y/p/b/c;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final e:Ljava/lang/String;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:I

.field public final c:Lb/a0/y/p/b/e;

.field public final d:Lb/a0/y/q/d;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "ConstraintsCmdHandler"

    invoke-static {v0}, Lb/a0/m;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb/a0/y/p/b/c;->e:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;ILb/a0/y/p/b/e;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/a0/y/p/b/c;->a:Landroid/content/Context;

    iput p2, p0, Lb/a0/y/p/b/c;->b:I

    iput-object p3, p0, Lb/a0/y/p/b/c;->c:Lb/a0/y/p/b/e;

    .line 1
    iget-object p2, p3, Lb/a0/y/p/b/e;->c:Lb/a0/y/t/t/a;

    .line 2
    new-instance p3, Lb/a0/y/q/d;

    const/4 v0, 0x0

    invoke-direct {p3, p1, p2, v0}, Lb/a0/y/q/d;-><init>(Landroid/content/Context;Lb/a0/y/t/t/a;Lb/a0/y/q/c;)V

    iput-object p3, p0, Lb/a0/y/p/b/c;->d:Lb/a0/y/q/d;

    return-void
.end method
