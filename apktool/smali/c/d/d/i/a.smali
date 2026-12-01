.class public final synthetic Lc/d/d/i/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/d/g/f;


# static fields
.field public static final a:Lc/d/d/i/a;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/d/i/a;

    invoke-direct {v0}, Lc/d/d/i/a;-><init>()V

    sput-object v0, Lc/d/d/i/a;->a:Lc/d/d/i/a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lc/d/d/g/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lc/d/d/i/b;

    const-class v1, Landroid/content/Context;

    check-cast p1, Lc/d/d/g/v;

    invoke-virtual {p1, v1}, Lc/d/d/g/v;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    invoke-direct {v0, p1}, Lc/d/d/i/b;-><init>(Landroid/content/Context;)V

    return-object v0
.end method
