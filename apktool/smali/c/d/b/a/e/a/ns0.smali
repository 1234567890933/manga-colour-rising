.class public final synthetic Lc/d/b/a/e/a/ns0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/sb;


# static fields
.field public static final a:Lc/d/b/a/e/a/sb;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/ns0;

    invoke-direct {v0}, Lc/d/b/a/e/a/ns0;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/ns0;->a:Lc/d/b/a/e/a/sb;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final u(Lorg/json/JSONObject;)Ljava/lang/Object;
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/ai;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/ai;-><init>(Lorg/json/JSONObject;)V

    return-object v0
.end method
